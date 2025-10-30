import pytest
from utils.driver_factory import get_driver
from utils.csv_reader import read_csv
from utils.config_reader import read_config

@pytest.fixture(params=[b['browser'] for b in read_csv("data/browsers.csv")])
def setup(request):
    driver = get_driver(request.param)
    driver.maximize_window()
    driver.get(read_config()['url'])
    yield driver
    driver.quit()
