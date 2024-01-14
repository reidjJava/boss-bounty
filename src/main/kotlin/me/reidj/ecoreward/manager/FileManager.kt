package me.reidj.npcspawner.manager

import java.io.File
import java.io.IOException
import java.nio.file.*

class FileManager {

    private lateinit var path: Path

    fun createFileByPath(url: String) {
        path = Paths.get(File(url).toURI())
        if (isExists() && isDir(path)) {
            Files.createFile(path)
        }
    }

    private fun isExists(): Boolean {
        return !Files.exists(path)
    }

    private fun isDir(path: Path): Boolean {
        return !Files.isDirectory(path, LinkOption.NOFOLLOW_LINKS)
    }

    fun onWrite(bytes: ByteArray) {
        try {
            Files.write(path, bytes, StandardOpenOption.WRITE)
        } catch (e: IOException) {
            throw RuntimeException(e)
        }
    }

    fun onRead(): ByteArray {
        try {
            return Files.readAllBytes(path)
        } catch (e: IOException) {
            throw RuntimeException(e)
        }
    }
}