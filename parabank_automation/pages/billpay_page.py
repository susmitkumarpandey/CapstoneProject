from selenium.webdriver.common.by import By
import time

class BillPayPage:
    def __init__(self, driver):
        self.driver = driver

    def pay_bill(self, data):
        print("Navigating to Bill Pay page...")
        self.driver.find_element(By.LINK_TEXT, "Bill Pay").click()
        time.sleep(3)

        print("Filling Bill Payment form...")
        self.driver.find_element(By.NAME, "payee.name").send_keys(data['payee_name'])
        self.driver.find_element(By.NAME, "payee.address.street").send_keys(data['address'])
        self.driver.find_element(By.NAME, "payee.address.city").send_keys(data['city'])
        self.driver.find_element(By.NAME, "payee.address.state").send_keys(data['state'])
        self.driver.find_element(By.NAME, "payee.address.zipCode").send_keys(data['zipcode'])
        self.driver.find_element(By.NAME, "payee.phoneNumber").send_keys(data['phone'])
        self.driver.find_element(By.NAME, "payee.accountNumber").send_keys(data['account'])
        self.driver.find_element(By.NAME, "verifyAccount").send_keys(data['account'])
        self.driver.find_element(By.NAME, "amount").send_keys(data['amount'])
        time.sleep(1)

        print("Submitting Bill Payment...")
        self.driver.find_element(By.CSS_SELECTOR, "input[value='Send Payment']").click()
        time.sleep(3)

        assert "Bill Payment Complete" in self.driver.page_source
        print("[INFO] Bill paid successfully.")
