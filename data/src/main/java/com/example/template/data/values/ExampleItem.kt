package com.example.template.data.values

import com.google.gson.annotations.SerializedName

internal data class ExampleItem(
  @SerializedName("id") val id: Int,
  @SerializedName("name") val name: String
)