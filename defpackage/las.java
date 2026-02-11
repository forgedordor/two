package defpackage;

import android.content.ContentProviderClient;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import android.os.RemoteException;
import android.os.Trace;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
final class las {
    public static final /* synthetic */ int a = 0;
    private static final cub b = new cub(2);
    private static final Comparator c = new Comparator() { // from class: lap
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            byte[] bArr = (byte[]) obj;
            byte[] bArr2 = (byte[]) obj2;
            int i = las.a;
            int length = bArr.length;
            int length2 = bArr2.length;
            if (length != length2) {
                return length - length2;
            }
            for (int i2 = 0; i2 < bArr.length; i2++) {
                byte b2 = bArr[i2];
                byte b3 = bArr2[i2];
                if (b2 != b3) {
                    return b2 - b3;
                }
            }
            return 0;
        }
    };

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x024a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x024e, code lost:
    
        throw r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:129:0x00cb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d2 A[Catch: all -> 0x024a, TRY_LEAVE, TryCatch #4 {all -> 0x024a, all -> 0x020a, all -> 0x023c, blocks: (B:3:0x0007, B:4:0x000e, B:6:0x0014, B:13:0x0047, B:39:0x00cb, B:40:0x00d2, B:85:0x01eb, B:99:0x020b, B:100:0x020e, B:37:0x00c5, B:106:0x023d, B:107:0x0240, B:108:0x0241, B:41:0x00d9, B:83:0x01dc, B:84:0x01df, B:95:0x0203, B:96:0x0206, B:97:0x0209, B:7:0x0029, B:11:0x0034, B:15:0x004c, B:17:0x0052, B:19:0x005a, B:21:0x006d, B:22:0x0079, B:23:0x007f, B:25:0x0085, B:34:0x00bd, B:29:0x009f, B:31:0x00a5, B:33:0x00b9, B:35:0x00c1, B:101:0x020f, B:102:0x022f, B:103:0x0230, B:104:0x023b, B:10:0x002e), top: B:122:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01dc A[Catch: all -> 0x020a, Merged into TryCatch #4 {all -> 0x024a, all -> 0x020a, all -> 0x023c, blocks: (B:3:0x0007, B:4:0x000e, B:6:0x0014, B:13:0x0047, B:39:0x00cb, B:40:0x00d2, B:85:0x01eb, B:99:0x020b, B:100:0x020e, B:37:0x00c5, B:106:0x023d, B:107:0x0240, B:108:0x0241, B:41:0x00d9, B:83:0x01dc, B:84:0x01df, B:95:0x0203, B:96:0x0206, B:97:0x0209, B:7:0x0029, B:11:0x0034, B:15:0x004c, B:17:0x0052, B:19:0x005a, B:21:0x006d, B:22:0x0079, B:23:0x007f, B:25:0x0085, B:34:0x00bd, B:29:0x009f, B:31:0x00a5, B:33:0x00b9, B:35:0x00c1, B:101:0x020f, B:102:0x022f, B:103:0x0230, B:104:0x023b, B:10:0x002e), top: B:122:0x0007 }, TRY_ENTER] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static lbc a(Context context, List list) throws RemoteException {
        lbc lbcVar;
        Cursor cursorQuery;
        int i;
        String str;
        Uri uriWithAppendedId;
        String str2 = "content";
        plm.a("FontProvider.getFontFamilyResult");
        try {
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i3 >= list.size()) {
                    lbcVar = new lbc(arrayList);
                    break;
                }
                lat latVar = (lat) list.get(i3);
                PackageManager packageManager = context.getPackageManager();
                Resources resources = context.getResources();
                plm.a("FontProvider.getProvider");
                List listA = latVar.d;
                if (listA == null) {
                    listA = kyo.a(resources, latVar.e);
                }
                String str3 = latVar.a;
                String str4 = latVar.b;
                lar larVar = new lar(str3, str4, listA);
                cub cubVar = b;
                ProviderInfo providerInfoResolveContentProvider = (ProviderInfo) cubVar.c(larVar);
                if (providerInfoResolveContentProvider == null) {
                    providerInfoResolveContentProvider = packageManager.resolveContentProvider(str3, i2);
                    if (providerInfoResolveContentProvider == null) {
                        throw new PackageManager.NameNotFoundException(a.v(str3, "No package found for authority: "));
                    }
                    if (!providerInfoResolveContentProvider.packageName.equals(str4)) {
                        throw new PackageManager.NameNotFoundException("Found content provider " + str3 + ", but package was not " + latVar.b);
                    }
                    Signature[] signatureArr = packageManager.getPackageInfo(providerInfoResolveContentProvider.packageName, 64).signatures;
                    ArrayList arrayList2 = new ArrayList();
                    int length = signatureArr.length;
                    for (int i4 = i2; i4 < length; i4++) {
                        arrayList2.add(signatureArr[i4].toByteArray());
                    }
                    Comparator comparator = c;
                    Collections.sort(arrayList2, comparator);
                    int i5 = i2;
                    while (i5 < listA.size()) {
                        ArrayList arrayList3 = new ArrayList((Collection) listA.get(i5));
                        Collections.sort(arrayList3, comparator);
                        if (arrayList2.size() == arrayList3.size()) {
                            for (int i6 = i2; i6 < arrayList2.size(); i6++) {
                                if (Arrays.equals((byte[]) arrayList2.get(i6), (byte[]) arrayList3.get(i6))) {
                                }
                            }
                            cubVar.d(larVar, providerInfoResolveContentProvider);
                            Trace.endSection();
                            break;
                        }
                        i5++;
                        i2 = 0;
                    }
                    Trace.endSection();
                    providerInfoResolveContentProvider = null;
                    if (providerInfoResolveContentProvider != null) {
                        lbcVar = new lbc();
                        break;
                    }
                    String str5 = providerInfoResolveContentProvider.authority;
                    plm.a("FontProvider.query");
                    ArrayList arrayList4 = new ArrayList();
                    Uri uriBuild = new Uri.Builder().scheme(str2).authority(str5).build();
                    Uri uriBuild2 = new Uri.Builder().scheme(str2).authority(str5).appendPath("file").build();
                    ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uriBuild);
                    try {
                        String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
                        plm.a("ContentQueryWrapper.query");
                        try {
                            String[] strArr2 = {latVar.c};
                            if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                                cursorQuery = null;
                                try {
                                    if (cursorQuery != null && cursorQuery.getCount() > 0) {
                                        int columnIndex = cursorQuery.getColumnIndex("result_code");
                                        arrayList4 = new ArrayList();
                                        int columnIndex2 = cursorQuery.getColumnIndex("_id");
                                        int columnIndex3 = cursorQuery.getColumnIndex("file_id");
                                        int columnIndex4 = cursorQuery.getColumnIndex("font_ttc_index");
                                        int columnIndex5 = cursorQuery.getColumnIndex("font_weight");
                                        int columnIndex6 = cursorQuery.getColumnIndex("font_italic");
                                        while (cursorQuery.moveToNext()) {
                                            int i7 = columnIndex != -1 ? cursorQuery.getInt(columnIndex) : 0;
                                            int i8 = columnIndex4 != -1 ? cursorQuery.getInt(columnIndex4) : 0;
                                            if (columnIndex3 == -1) {
                                                i = columnIndex;
                                                str = str2;
                                                uriWithAppendedId = ContentUris.withAppendedId(uriBuild, cursorQuery.getLong(columnIndex2));
                                            } else {
                                                i = columnIndex;
                                                str = str2;
                                                uriWithAppendedId = ContentUris.withAppendedId(uriBuild2, cursorQuery.getLong(columnIndex3));
                                            }
                                            arrayList4.add(new lbd(uriWithAppendedId, i8, columnIndex5 != -1 ? cursorQuery.getInt(columnIndex5) : 400, columnIndex6 != -1 && cursorQuery.getInt(columnIndex6) == 1, i7));
                                            columnIndex = i;
                                            str2 = str;
                                        }
                                    }
                                    String str6 = str2;
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    laq.a(contentProviderClientAcquireUnstableContentProviderClient);
                                    lbd[] lbdVarArr = (lbd[]) arrayList4.toArray(new lbd[0]);
                                    Trace.endSection();
                                    arrayList.add(lbdVarArr);
                                    i3++;
                                    i2 = 0;
                                    str2 = str6;
                                } catch (Throwable th) {
                                    th = th;
                                }
                            } else {
                                try {
                                    cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uriBuild, strArr, "query = ?", strArr2, null, null);
                                } catch (RemoteException e) {
                                    Log.w("FontsProvider", "Unable to query the content provider", e);
                                }
                                if (cursorQuery != null) {
                                    int columnIndex7 = cursorQuery.getColumnIndex("result_code");
                                    arrayList4 = new ArrayList();
                                    int columnIndex22 = cursorQuery.getColumnIndex("_id");
                                    int columnIndex32 = cursorQuery.getColumnIndex("file_id");
                                    int columnIndex42 = cursorQuery.getColumnIndex("font_ttc_index");
                                    int columnIndex52 = cursorQuery.getColumnIndex("font_weight");
                                    int columnIndex62 = cursorQuery.getColumnIndex("font_italic");
                                    while (cursorQuery.moveToNext()) {
                                    }
                                }
                                String str62 = str2;
                                if (cursorQuery != null) {
                                }
                                laq.a(contentProviderClientAcquireUnstableContentProviderClient);
                                lbd[] lbdVarArr2 = (lbd[]) arrayList4.toArray(new lbd[0]);
                                Trace.endSection();
                                arrayList.add(lbdVarArr2);
                                i3++;
                                i2 = 0;
                                str2 = str62;
                            }
                        } finally {
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cursorQuery = null;
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    laq.a(contentProviderClientAcquireUnstableContentProviderClient);
                    throw th;
                }
                Trace.endSection();
                if (providerInfoResolveContentProvider != null) {
                }
            }
            return lbcVar;
        } catch (Throwable th3) {
            throw th3;
        } finally {
        }
    }
}
