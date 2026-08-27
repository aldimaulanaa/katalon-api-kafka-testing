import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import groovy.json.JsonSlurper

// 1. PRODUCER: Kirim Data via POST Request
def responsePost = WS.sendRequest(findTestObject('API_Testing/POST_CreateUser'))
WS.verifyResponseStatusCode(responsePost, 201)

def jsonPost = new JsonSlurper().parseText(responsePost.getResponseBodyContent())
WS.verifyEqual(jsonPost.name, "John Doe")
println("Producer Success: User ID " + jsonPost.id + " created.")

// 2. CONSUMER: Menerima & Memvalidasi Data via GET Request
def responseGet = WS.sendRequest(findTestObject('API_Testing/GET_SingleUser'))
WS.verifyResponseStatusCode(responseGet, 200)

def jsonGet = new JsonSlurper().parseText(responseGet.getResponseBodyContent())
WS.verifyEqual(jsonGet.data.id, 2)
println("Consumer Success: Fetched user " + jsonGet.data.first_name)