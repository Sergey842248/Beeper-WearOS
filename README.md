# Beeper WearOS App

A fully functional WearOS app for the Beeper messaging platform.

## Features

- **Chat List**: Shows all available chats with latest messages and unread counts
- **Chat Detail**: Complete message view with timestamp display
- **Send Messages**: Simple text input and sending
- **WearOS Optimized**: Specifically developed for small screens and WearOS design guidelines
- **API Integration**: Full integration with the Beeper API (http://YOUR_IP_ADDRESS:23373/v1)

## Technical Implementation

### Architecture
- **MVVM Architecture** with Hilt Dependency Injection
- **Repository Pattern** for data management
- **Retrofit** for HTTP API communication
- **Jetpack Compose** for WearOS-optimized UI
- **Navigation Compose** for screen navigation

### Project Structure
```
app/src/main/java/com/future/beeper/
├── data/
│   ├── api/
│   │   └── BeeperApi.kt          # API Interface
│   ├── model/
│   │   ├── Chat.kt              # Chat data model
│   │   └── Message.kt           # Message data model
│   └── repository/
│       ├── ApiService.kt        # HTTP configuration
│       └── BeeperRepository.kt  # Repository implementation
├── di/
│   └── AppModule.kt             # Hilt Dependency Injection
├── presentation/
│   ├── navigation/
│   │   └── NavGraph.kt          # Navigation configuration
│   ├── ui/screens/
│   │   ├── ChatListScreen.kt    # Chat list UI
│   │   └── ChatDetailScreen.kt  # Chat detail UI
│   ├── viewmodel/
│   │   ├── ChatListViewModel.kt # Chat list ViewModel
│   │   └── ChatDetailViewModel.kt # Chat detail ViewModel
│   ├── theme/
│   │   └── Theme.kt             # App theme
│   ├── MainActivity.kt          # Main activity
│   └── BeeperApplication.kt     # Application class
```

### API Endpoints
The app communicates with the following API endpoints:
- `GET /chats` - Load all chats
- `GET /chats/{chatId}/messages` - Load messages for chat
- `POST /messages` - Send new message
- `GET /chats/{chatId}` - Load chat details

## Installation & Setup

1. **Build project**:
   ```bash
   ./gradlew build
   ```

2. **Install on WearOS device**:
   ```bash
   ./gradlew installDebug
   ```

3. **Start Beeper API** (if not already active):
   The app expects the Beeper API at `http://YOUR_IP_ADDRESS:23373/v1`

## UI/UX Features

- **Circular layouts** optimized for WearOS displays
- **Scrollable lists** for chats and messages
- **Auto-scroll** to new messages
- **Loading states** with progress indicators
- **Error handling** with retry buttons
- **TimeText** integration for WearOS compliance
- **Vignette effects** for better readability

## Development

### Dependencies
- Jetpack Compose for WearOS
- Hilt for Dependency Injection
- Retrofit for HTTP communication
- Navigation Compose
- Coroutines for asynchronous operations

### Build Variants
- **Debug**: With logging and debug tools
- **Release**: Optimized production version

## API Compatibility

The app is compatible with the Beeper API v1 and uses:
- JSON requests and responses
- Standard HTTP methods (GET, POST)
- Error handling for API errors
- Timeout handling for network requests

## WearOS-specific Optimizations

- **Small displays**: Components specially optimized for WearOS screen sizes
- **Touch interactions**: Large touch targets for finger navigation
- **Rotary input**: Support for Crown navigation (in future versions)
- **Haptic Feedback**: Ready for Taptic Engine integration



## Known Issues
- **Sender names**: Sender names in chats are only displayed as 'Unknown Sender'.
- **Laggy**: It's very laggy and slow.
- **Not for production**: This repo is only a inspiration for others it's not meant to be a production ready application.