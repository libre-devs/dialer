package org.libre.phone.models

sealed class Events {
    data object RefreshCallLog : Events()
}
