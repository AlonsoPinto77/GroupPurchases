package com.switchcasetech.grouppurchases.utils

import android.content.Context
import android.graphics.Bitmap
import android.preference.PreferenceManager
import android.util.*
import com.switchcasetech.data.utils.LocalStorage
import org.apache.batik.transcoder.image.PNGTranscoder
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale


class SharedUtils(private val localStorage: LocalStorage? =null, private val context: Context) {

    fun getDate(): String {
        val dateFormat = SimpleDateFormat("yyyyMMdd", Locale.US)
        val date = Date()
        return dateFormat.format(date)
    }

    fun getTime(): String {
        val dateFormat = SimpleDateFormat("HH:mm:ss", Locale.US)
        val date = Date()
        return dateFormat.format(date)
    }

    fun getDate(date: String): String {
        val inputFormat = SimpleDateFormat("dd/MM/yyyy", Locale.US)
        val outputFormat = SimpleDateFormat("yyyyMMdd", Locale.US)
        val newDate = inputFormat.parse(date)
        return outputFormat.format(newDate)
    }

    fun dateAfterCompare(date: String): Boolean {
        val dateFormat = SimpleDateFormat("yyyyMMdd", Locale.US)
        val dateNowString = dateFormat.format(Date())
        val dateNow: Long = dateNowString.toLong()
        val dateCompare: Long = date.toLong()
        return dateCompare >= dateNow
    }

    fun setLocalToken(context: Context, localToken: String?) {
        val preferences = PreferenceManager.getDefaultSharedPreferences(context)
        val editor = preferences.edit()
        editor.putString(LOCAL_TOKEN, localToken)
        editor.apply()
    }

    fun getLocalToken(context: Context): String? {
        val preferences = PreferenceManager.getDefaultSharedPreferences(context)
        return preferences.getString(LOCAL_TOKEN, null)
    }

    fun setUuid(context: Context, uuid: String?) {
        val preferences = PreferenceManager.getDefaultSharedPreferences(context)
        val editor = preferences.edit()
        editor.putString(UUID, uuid)
        editor.apply()
    }

    fun getUuid(context: Context): String? {
        val preferences = PreferenceManager.getDefaultSharedPreferences(context)
        return preferences.getString(UUID, null)
    }

    fun decodeSvgToString(svgImageData: String): String {
        val data = svgImageData.substring(svgImageData.indexOf(",") + 1)
        return Base64.decode(data.toByteArray(), Base64.DEFAULT).decodeToString()
    }

    /*fun svgToVectorDrawable(byteArray: ByteArray) : Bitmap{
        val transcoder = PNGTranscoder()
    }*/
}