package defpackage;

import android.app.usage.StorageStats;
import android.app.usage.StorageStatsManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.PackageStats;
import android.os.Process;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import java.io.IOException;
import java.util.Iterator;
import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dztn {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0063 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static PackageStats a(Context context) throws PackageManager.NameNotFoundException, IOException {
        UUID uuidFromString;
        ecem.b();
        StorageManager storageManager = (StorageManager) context.getSystemService(StorageManager.class);
        if (storageManager == null) {
            ((ekrd) ((ekrd) dzfq.a.j()).h("com/google/android/libraries/performance/primes/metrics/storage/PackageStatsCaptureO", "getPackageStats", 30, "PackageStatsCaptureO.java")).q("StorageManager is not available");
            return null;
        }
        StorageStatsManager storageStatsManagerM506m = iy$$ExternalSyntheticApiModelOutline1.m506m(context.getSystemService(iy$$ExternalSyntheticApiModelOutline1.m514m()));
        if (storageStatsManagerM506m == null) {
            ((ekrd) ((ekrd) dzfq.a.j()).h("com/google/android/libraries/performance/primes/metrics/storage/PackageStatsCaptureO", "getPackageStats", 35, "PackageStatsCaptureO.java")).q("StorageStatsManager is not available");
            return null;
        }
        String packageName = context.getPackageName();
        PackageStats packageStats = new PackageStats(packageName);
        Iterator it = storageManager.getStorageVolumes().iterator();
        while (it.hasNext()) {
            StorageVolume storageVolumeM526m = iy$$ExternalSyntheticApiModelOutline3.m526m(it.next());
            if (storageVolumeM526m.getState().equals("mounted")) {
                String uuid = storageVolumeM526m.getUuid();
                if ("1AEF-1A1E".equals(uuid)) {
                    uuidFromString = null;
                    if (uuidFromString == null) {
                        try {
                            StorageStats storageStatsQueryStatsForPackage = storageStatsManagerM506m.queryStatsForPackage(uuidFromString, packageName, Process.myUserHandle());
                            if (StorageManager.UUID_DEFAULT.equals(uuidFromString)) {
                                packageStats.codeSize += storageStatsQueryStatsForPackage.getAppBytes();
                                packageStats.dataSize += storageStatsQueryStatsForPackage.getDataBytes() - storageStatsQueryStatsForPackage.getCacheBytes();
                                packageStats.cacheSize += storageStatsQueryStatsForPackage.getCacheBytes();
                            } else {
                                packageStats.externalCodeSize += storageStatsQueryStatsForPackage.getAppBytes();
                                packageStats.externalDataSize += storageStatsQueryStatsForPackage.getDataBytes() - storageStatsQueryStatsForPackage.getCacheBytes();
                                packageStats.externalCacheSize += storageStatsQueryStatsForPackage.getCacheBytes();
                            }
                        } catch (PackageManager.NameNotFoundException | IOException | RuntimeException e) {
                            ((ekrd) ((ekrd) ((ekrd) dzfq.a.j()).g(e)).h("com/google/android/libraries/performance/primes/metrics/storage/PackageStatsCaptureO", "getPackageStats", '3', "PackageStatsCaptureO.java")).q("queryStatsForPackage() call failed");
                        }
                    }
                } else {
                    try {
                        ((ekrd) ((ekrd) dzfq.a.e()).h("com/google/android/libraries/performance/primes/metrics/storage/PackageStatsCaptureO", "getUuid", 71, "PackageStatsCaptureO.java")).t("UUID for %s", uuid);
                        uuidFromString = uuid == null ? StorageManager.UUID_DEFAULT : UUID.fromString(uuid);
                    } catch (IllegalArgumentException e2) {
                        ((ekrd) ((ekrd) ((ekrd) dzfq.a.j()).g(e2)).h("com/google/android/libraries/performance/primes/metrics/storage/PackageStatsCaptureO", "getUuid", 76, "PackageStatsCaptureO.java")).t("Invalid UUID format: '%s'", uuid);
                    }
                    if (uuidFromString == null) {
                    }
                }
            }
        }
        return packageStats;
    }
}
