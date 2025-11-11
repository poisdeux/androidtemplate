package com.example.template.presentation.utilities.mappers

import com.example.template.domain.enum.ErrorTypes
import com.example.template.presentation.utilities.R
import com.example.template.presentation.utilities.vo.StringResource

@JvmName("ErrorTypesStringResource")
fun <T> ErrorTypes.convert(result: (StringResource) -> T) : T {
    return result(
        StringResource(
            when (this) {
                ErrorTypes.NO_SPACE_LEFT_ON_DEVICE -> R.string.no_space_left_on_device
                ErrorTypes.CHECK_NETWORK_CONNECTION -> R.string.check_your_network_connection
                ErrorTypes.NETWORK_DISABLED -> R.string.network_is_disabled
                ErrorTypes.BACKEND_ISSUE -> R.string.there_seems_to_be_an_issue_on_our_side_we_are_working_on_it_and_hope_to_be_back_on_our_feet_soon
                ErrorTypes.UNKNOWN -> R.string.oops_something_went_wrong
            }
        )
    )
}