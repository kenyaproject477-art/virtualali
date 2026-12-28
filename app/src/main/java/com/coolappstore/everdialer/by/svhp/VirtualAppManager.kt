package com.coolappstore.everdialer.by.svhp

import android.content.Context
import android.content.pm.ApplicationInfo
import android.net.Uri
import top.niunaijun.blackbox.BlackBoxCore

object VirtualAppManager {
    const val DEFAULT_USER_ID = 0

    fun cloneExistingApp(packageName: String): Boolean = try {
        BlackBoxCore.get().installPackageAsUser(packageName, DEFAULT_USER_ID).success
    } catch (error: Throwable) {
        error.printStackTrace()
        false
    }

    fun installApkIntoVirtual(context: Context, uri: Uri): Boolean = try {
        val result = BlackBoxCore.get().installPackageAsUser(uri, DEFAULT_USER_ID)
        result.success
    } catch (error: Throwable) {
        error.printStackTrace()
        false
    }

    fun launchVirtualApp(packageName: String): Boolean = try {
        BlackBoxCore.get().launchApk(packageName, DEFAULT_USER_ID)
    } catch (error: Throwable) {
        error.printStackTrace()
        false
    }

    fun listVirtualApps(): List<ApplicationInfo> = try {
        BlackBoxCore.get().getInstalledApplications(0, DEFAULT_USER_ID) ?: emptyList()
    } catch (error: Throwable) {
        error.printStackTrace()
        emptyList()
    }

    fun uninstallFromVirtual(packageName: String): Boolean = try {
        BlackBoxCore.get().uninstallPackageAsUser(packageName, DEFAULT_USER_ID)
        true
    } catch (error: Throwable) {
        error.printStackTrace()
        false
    }

    fun installGms(): Boolean = try {
        BlackBoxCore.get().installGms(DEFAULT_USER_ID).success
    } catch (error: Throwable) {
        error.printStackTrace()
        false
    }

    fun uninstallGms(): Boolean = try {
        BlackBoxCore.get().uninstallGms(DEFAULT_USER_ID)
    } catch (error: Throwable) {
        error.printStackTrace()
        false
    }

    fun isGmsInstalled(): Boolean = try {
        BlackBoxCore.get().isInstallGms(DEFAULT_USER_ID)
    } catch (_: Throwable) {
        false
    }
}
