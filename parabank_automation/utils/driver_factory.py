from selenium import webdriver
from webdriver_manager.chrome import ChromeDriverManager
from webdriver_manager.microsoft import EdgeChromiumDriverManager

def get_driver(browser):
    if browser == "chrome":
        return webdriver.Chrome()
    elif browser == "edge":
        return webdriver.Edge()
    else:
        raise ValueError("Unsupported browser")
