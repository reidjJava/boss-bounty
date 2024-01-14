package me.reidj.ecoreward.user

import java.util.UUID

data class User(
    val uuid: UUID,
    var econ: Int
) {
    override fun toString() = "$uuid:$econ"
}
