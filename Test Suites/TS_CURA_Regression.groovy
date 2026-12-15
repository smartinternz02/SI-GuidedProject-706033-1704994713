import com.kms.katalon.core.annotation.SetUp
import com.kms.katalon.core.annotation.SetupTestCase
import com.kms.katalon.core.annotation.TearDown
import com.kms.katalon.core.annotation.TearDownTestCase
import com.kms.katalon.core.util.KeywordUtil

@SetUp(skipped = false)
def setUp() {
	KeywordUtil.logInfo('Initializing TS_CURA_Regression test suite execution.')
}

@TearDown(skipped = false)
def tearDown() {
	KeywordUtil.logInfo('Completed TS_CURA_Regression test suite execution.')
}

@SetupTestCase(skipped = true)
def setupTestCase() {
}

@TearDownTestCase(skipped = true)
def tearDownTestCase() {
}
