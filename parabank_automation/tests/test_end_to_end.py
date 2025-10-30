import pytest, time
from utils.csv_reader import read_csv
from utils.json_utils import save_user
from pages.register_page import RegisterPage
from pages.billpay_page import BillPayPage
from pages.transactions_page import TransactionsPage

class TestEndToEnd:

    def test_end_to_end(self, setup):
        driver = setup

        print("\n[STEP 1] Reading test data...")
        reg_data = read_csv("data/registration.csv")[0]
        bill_data = read_csv("data/billpay.csv")[0]
        trans_data = read_csv("data/transactions.csv")[0]
        time.sleep(1)

        print("[STEP 2] Registering new user...")
        reg_page = RegisterPage(driver)
        user_data = reg_page.register_new_user(reg_data)
        save_user(user_data)
        time.sleep(3)

        print("[STEP 3] Paying a bill...")
        bill_page = BillPayPage(driver)
        bill_page.pay_bill(bill_data)
        time.sleep(3)

        print("[STEP 4] Finding transactions and logging out...")
        trans_page = TransactionsPage(driver)
        trans_page.find_transactions(trans_data)
