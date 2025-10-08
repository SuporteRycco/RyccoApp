package com.example.ryccoptt.DTOs

import java.util.Objects

data class ResponseDTO<T>(
    var message : String?,
    var data : T?,
    var status : Boolean = false
)
