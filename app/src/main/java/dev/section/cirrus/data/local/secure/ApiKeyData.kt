package dev.section.cirrus.data.local.secure

import androidx.datastore.core.Serializer
import androidx.datastore.tink.AeadSerializer
import com.google.crypto.tink.Aead
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import java.io.InputStream
import java.io.OutputStream

@Serializable
data class ApiKeyData(val key: String = "")

object ApiKeyDataSerializer : Serializer<ApiKeyData> {
    override val defaultValue: ApiKeyData = ApiKeyData()

    override suspend fun readFrom(input: InputStream): ApiKeyData =
        Json.decodeFromString(ApiKeyData.serializer(), input.readBytes().decodeToString())

    override suspend fun writeTo(t: ApiKeyData, output: OutputStream) {
        output.write(Json.encodeToString(ApiKeyData.serializer(), t).encodeToByteArray())
    }
}

fun encryptedApiKeySerializer(aead: Aead): Serializer<ApiKeyData> =
    AeadSerializer(aead, ApiKeyDataSerializer, "api_key".encodeToByteArray())
