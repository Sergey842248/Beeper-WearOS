# Beeper WearOS App - API Key Configuration

## API Key Setup

The Beeper WearOS app requires an API key for communication with the Beeper API.

### 1. Get API Key

1. **Visit Beeper Dashboard**: Go to your Beeper Dashboard
2. **Open API section**: Navigate to API settings
3. **Generate API Key**: Create a new API key for WearOS
4. **Copy key**: Copy the generated API key

### 2. Configure API Key in App

#### Option A: Runtime via App (Recommended)
```kotlin
// Set API key through the app
ApiService.updateApiKey(context, "your-beeper-api-key-here")
```

#### Option B: Directly in Configuration
Edit the file `app/src/main/java/com/future/beeper/config/ApiConfig.kt`:

```kotlin
// Change this constant:
const val DEFAULT_API_KEY = "your-beeper-api-key-here"
```

#### Option C: Via SharedPreferences (Programmatic)
```kotlin
// Set API key in SharedPreferences
ApiConfig.setApiKey(context, "your-beeper-api-key-here")
```

### 3. Configure API Endpoints

The app is configured by default to `http://YOUR_IP_ADDRESS:23373/v1/`. Change it:

```kotlin
// Set alternative Base URL
ApiConfig.setBaseUrl(context, "http://YOUR_IP_ADDRESS:23373/v1/")
```

### 4. Available API Headers

The app automatically sends the following headers with each request:

```http
Content-Type: application/json
Accept: application/json
Authorization: Bearer {your-api-key}
X-API-Key: {your-api-key}
User-Agent: BeeperWearOS/1.0
```

### 5. Security Notes

- **Don't hardcode API key**: Don't use Option B in production environments
- **Use SharedPreferences**: The app securely stores the API key in SharedPreferences
- **Prefer HTTPS**: Use HTTPS for API endpoints in production environments

### 6. Debugging

The app automatically enables HTTP logging for debug builds. You can view the logs in Android Studio:

```
HTTP
  Request: GET /chats
    Headers: Authorization: Bearer {your-api-key}
    Body: (empty)
  
  Response: 200 OK
    Headers: Content-Type: application/json
    Body: [{"id":"chat1","name":"Test Chat"}]
```

### 7. Error Handling

Common API errors:

| HTTP Status | Meaning | Solution |
|-------------|---------|----------|
| 401 Unauthorized | Invalid API key | Check and reset API key |
| 403 Forbidden | No permission | Check API key permissions |
| 404 Not Found | Wrong URL | Check Base URL |
| 500 Server Error | Server problem | Check server status |

### 8. Code Example for Dynamic Configuration

```kotlin
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Set API key at app startup
        val sharedPrefs = getSharedPreferences("beeper_api_config", Context.MODE_PRIVATE)
        val apiKey = sharedPrefs.getString("api_key", "beeper-api-key-placeholder")
        
        if (apiKey == "beeper-api-key-placeholder") {
            // Query API key from user (e.g., via Settings)
            showApiKeyDialog()
        } else {
            // Use API key
            ApiService.updateApiKey(this, apiKey)
        }
        
        setContent {
            WearApp()
        }
    }
    
    private fun showApiKeyDialog() {
        // Implement dialog for API key input
    }
}
```

### 9. Support

For API configuration issues:

1. **Check log files**: Look in Android Studio logs
2. **Verify API key**: Make sure the key is correct
3. **Test network connection**: Check API server accessibility
4. **Beeper documentation**: Consult official Beeper API documentation
