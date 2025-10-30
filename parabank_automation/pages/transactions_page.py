from selenium.webdriver.common.by import By
from selenium.webdriver.support.ui import WebDriverWait
from selenium.webdriver.support import expected_conditions as EC
from selenium.common.exceptions import TimeoutException
import time

class TransactionsPage:
    def __init__(self, driver):
        self.driver = driver
        self.wait = WebDriverWait(driver, 15)

    def find_transactions(self, data):
        print("Navigating to Find Transactions page...")
        self.wait.until(EC.element_to_be_clickable((By.LINK_TEXT, "Find Transactions"))).click()

        # Wait for the amount input to load
        self.wait.until(EC.presence_of_element_located((By.ID, "amount")))
        print(f"Searching transactions by amount: {data['amount']}")

        amount_box = self.driver.find_element(By.ID, "amount")
        amount_box.clear()
        amount_box.send_keys(data['amount'])

        # Click the Find Transactions button by ID
        print("Clicking the 'Find Transactions' button...")
        find_btn = self.wait.until(EC.element_to_be_clickable((By.ID, "findByAmount")))
        find_btn.click()

        # Wait for the results table to appear
        print("Waiting for transaction results to load...")
        results_visible = False
        try:
            self.wait.until(EC.presence_of_element_located((By.ID, "transactionTable")))
            results_visible = True
            print("[INFO] Transactions table found.")
        except TimeoutException:
            print("[WARN] Transaction table not found. It might be empty.")

        # ✅ New: Keep page visible for a few seconds before logout
        if results_visible:
            print("[PAUSE] Viewing transactions for 5 seconds before logging out...")
            time.sleep(5)
        else:
            print("[PAUSE] Waiting 3 seconds before logging out (no results).")
            time.sleep(3)

        # Log out
        print("[STEP] Logging out after viewing transactions...")
        try:
            logout_link = self.wait.until(EC.element_to_be_clickable((By.LINK_TEXT, "Log Out")))
            logout_link.click()
            print("[INFO] Logged out successfully.\n")
        except TimeoutException:
            print("[ERROR] Log Out link not found — possibly already logged out.")
