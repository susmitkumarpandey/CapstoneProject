from selenium.webdriver.common.by import By
from .base_page import BasePage

class LogoutPage(BasePage):
    def logout(self):
        self.driver.find_element(By.LINK_TEXT, "Log Out").click()
        print("[INFO] Logged out successfully.")
