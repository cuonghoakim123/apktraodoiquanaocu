package com.app.clothexchange.utils

object Constants {
    
    // Intent extras
    const val EXTRA_PRODUCT_ID = "PRODUCT_ID"
    const val EXTRA_USER_ID = "USER_ID"
    const val EXTRA_CONVERSATION_ID = "CONVERSATION_ID"
    
    // Shared preferences keys
    const val PREF_AUTH_TOKEN = "auth_token"
    const val PREF_USER_ID = "user_id"
    const val PREF_THEME_MODE = "theme_mode"
    
    // Request codes
    const val REQUEST_CODE_PICK_IMAGE = 1001
    const val REQUEST_CODE_CAMERA = 1002
    const val REQUEST_CODE_PERMISSIONS = 1003
    
    // Permissions
    val REQUIRED_PERMISSIONS = arrayOf(
        android.Manifest.permission.CAMERA,
        android.Manifest.permission.READ_EXTERNAL_STORAGE
    )
    
    // Product condition status
    val CONDITION_STATUS_LIST = listOf(
        "new" to "Mới 100%",
        "like_new" to "Như mới",
        "90%" to "Mới 90%",
        "80%" to "Mới 80%",
        "old" to "Cũ"
    )
    
    // Product status
    val PRODUCT_STATUS_LIST = listOf(
        "available" to "Còn hàng",
        "sold" to "Đã bán",
        "exchanged" to "Đã trao đổi",
        "reserved" to "Đã đặt trước"
    )
    
    // Sizes
    val SIZE_LIST = listOf("XS", "S", "M", "L", "XL", "XXL", "Free Size")
    
    // Upload limits
    const val MAX_IMAGE_SIZE_MB = 5
    const val MAX_IMAGES_COUNT = 5
    
    // Pagination
    const val PAGE_SIZE = 20
    const val INITIAL_PAGE = 1
    
    // Timeouts
    const val NETWORK_TIMEOUT_SECONDS = 30L
    const val SOCKET_TIMEOUT_SECONDS = 30L
    
    // Date formats
    const val DATE_FORMAT = "dd/MM/yyyy HH:mm"
    const val DATE_FORMAT_SHORT = "dd/MM/yyyy"
    const val TIME_FORMAT = "HH:mm"
    
    // Socket events
    const val SOCKET_EVENT_NEW_MESSAGE = "new_message"
    const val SOCKET_EVENT_MESSAGE_SENT = "message_sent"
    const val SOCKET_EVENT_TYPING = "typing"
    const val SOCKET_EVENT_STOP_TYPING = "stop_typing"
    const val SOCKET_EVENT_USER_TYPING = "user_typing"
    const val SOCKET_EVENT_USER_STOP_TYPING = "user_stop_typing"
}












