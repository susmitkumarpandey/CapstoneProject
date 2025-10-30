from selenium.common.exceptions import NoAlertPresentException

class BasePage:
    def __init__(self, driver):
        self.driver = driver

    def handle_alert(self):
        try:
            alert = self.driver.switch_to.alert
            print(f"[INFO] Alert: {alert.text}")
            alert.accept()
        except NoAlertPresentException:
            pass
