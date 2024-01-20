package me.reidj.bossbounty.user

import java.util.UUID

data class User(
    val uuid: UUID,
    var reward: Int
) {
}
