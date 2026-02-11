package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.database.Cursor;
import android.net.Uri;
import android.telephony.PhoneNumberUtils;
import android.text.TextUtils;
import j$.util.concurrent.ConcurrentHashMap;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bacb {
    private static final ArrayList e;
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    private final fcsu f;
    private final fcsu g;
    private boolean h;
    private boolean i;
    private boolean j;
    private baca k;
    private static final cqce c = cqce.g("Bugle", "CequintCallerIdManager");
    static final cczv a = cdag.q(166321560, "enable_cequint_permission_check_pre_observer");
    private static final Uri d = Uri.parse("content://com.cequint.ecid/external/lookup/sms");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        ArrayList arrayList = new ArrayList(5);
        e = arrayList;
        arrayList.add(0, new byte[]{26, 12, -8, -115, 91, -30, 106, -19, 80, -123, -2, -120, -96, -98, -20, 37, 30, -54, 22, -105, 80, -38, 33, -52, 24, -55, -104, -81, 38, -51, 6, 113});
        arrayList.add(1, new byte[]{-54, 47, -82, -12, 9, -17, 76, 121, -8, 76, -40, -105, -65, 26, 21, 15, -16, 94, 84, 116, -74, 74, -54, -51, 5, 126, 30, -104, -58, 31, 92, 69});
        arrayList.add(2, new byte[]{-26, 122, 14, -80, 118, 78, -61, 40, -73, -63, 27, 27, -48, -124, 40, -90, 22, -39, -13, -21, -80, 32, -89, -40, -33, 20, 114, -127, 76, 19, -13, -55});
        arrayList.add(3, new byte[]{26, -70, -94, -124, 12, 97, -106, 9, -111, 94, -111, -107, 61, 41, 60, -112, -20, -76, -119, 29, -64, -79, 35, 88, -104, -21, -26, -44, 9, -27, -114, -99});
        arrayList.add(4, new byte[]{39, -7, 109, -70, -73, 123, 49, -10, -107, 62, 76, -46, -62, -34, -2, 21, -11, -41, -57, -113, 7, 61, -41, 22, 32, 24, -17, 71, 107, 9, 124, 52});
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bacb(fcsu fcsuVar, fcsu fcsuVar2) {
        this.f = fcsuVar;
        this.g = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static String c(Cursor cursor, int i) {
        if (cursor.isNull(i)) {
            return null;
        }
        String string = cursor.getString(i);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return string;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x008b, code lost:
    
        if (r10 == 0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x008d, code lost:
    
        if (r10 == 1) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0090, code lost:
    
        if (r10 == 2) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0093, code lost:
    
        if (r10 == 4) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0095, code lost:
    
        r3.p("This is SprintPackage Caller Name ID APK.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x009b, code lost:
    
        r3.p("This is Sprint Support Package Caller Name ID APK.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a1, code lost:
    
        r3.p("This is VZWPackage Caller Name ID APK.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a7, code lost:
    
        r3.p("This is 2048-signed Caller Name ID APK.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00ad, code lost:
    
        r3.p("This is 1024-signed Caller Name ID APK.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b2, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b4, code lost:
    
        r13 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b6, code lost:
    
        r13 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ca, code lost:
    
        defpackage.bacb.c.o("Device does not have the algorithm to hash the signatures.", r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00d4, code lost:
    
        r0 = defpackage.bacb.c.b();
        r0.I("Couldn't find package info");
        r0.A("packageName", r2);
        r0.s(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00e5, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean d(Context context) throws NoSuchAlgorithmException {
        boolean z = true;
        if (((cqjy) this.f.b()).r) {
            return true;
        }
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            c.p("Failed to get PackageManager!");
            return false;
        }
        ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider("com.cequint.ecid", 128);
        if (providerInfoResolveContentProvider == null) {
            cqbd cqbdVarC = c.c();
            cqbdVarC.I("No content provider.");
            cqbdVarC.A("authority", "com.cequint.ecid");
            cqbdVarC.r();
            return false;
        }
        String str = providerInfoResolveContentProvider.packageName;
        if (str == null) {
            c.n("Can't get valid package name.");
            return false;
        }
        cqce cqceVar = c;
        cqbd cqbdVarC2 = cqceVar.c();
        cqbdVarC2.I("Content provider.");
        cqbdVarC2.A("packageName", str);
        cqbdVarC2.r();
        try {
            boolean z2 = false;
            for (Signature signature : packageManager.getPackageInfo(str, 64).signatures) {
                try {
                    byte[] byteArray = signature.toByteArray();
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA256");
                    messageDigest.update(byteArray);
                    byte[] bArrDigest = messageDigest.digest();
                    Iterator it = e.iterator();
                    int i = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (Arrays.equals((byte[]) it.next(), bArrDigest)) {
                            break;
                        }
                        i++;
                    }
                    if (!z2) {
                        return false;
                    }
                } catch (PackageManager.NameNotFoundException e2) {
                    e = e2;
                    z = z2;
                } catch (NoSuchAlgorithmException e3) {
                    e = e3;
                    z = z2;
                }
            }
            return z2;
        } catch (PackageManager.NameNotFoundException e4) {
            e = e4;
            z = false;
        } catch (NoSuchAlgorithmException e5) {
            e = e5;
            z = false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0302 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:149:? A[Catch: SecurityException -> 0x030b, SYNTHETIC, TRY_LEAVE, TryCatch #2 {SecurityException -> 0x030b, blocks: (B:39:0x010c, B:46:0x0144, B:76:0x0229, B:114:0x02ea, B:129:0x030a, B:128:0x0307, B:125:0x0302), top: B:142:0x010c, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final baca a(Context context, String str) throws Throwable {
        baca bacaVar;
        Cursor cursorQuery;
        Throwable th;
        Cursor cursor;
        baca bacaVar2;
        Cursor cursor2;
        String string;
        Uri uriF;
        if (str == null) {
            cqbd cqbdVarA = c.a();
            cqbdVarA.I("getCequintCallerIdContact: null");
            cqbdVarA.r();
            return null;
        }
        cczv cczvVar = a;
        if (((Boolean) cczvVar.e()).booleanValue() && !((cqjy) this.f.b()).r) {
            fcsu fcsuVar = this.g;
            if (!((crma) fcsuVar.b()).h() || !((crma) fcsuVar.b()).g()) {
                cqbd cqbdVarB = c.b();
                cqbdVarB.I("don't have permission for cequint");
                cqbdVarB.r();
                return new baca();
            }
        }
        cqce cqceVar = c;
        cqbd cqbdVarA2 = cqceVar.a();
        cqbdVarA2.I("getCequintCallerIdContact:");
        cqbdVarA2.D("number", str);
        cqbdVarA2.r();
        if (!this.h) {
            context.getContentResolver().registerContentObserver(d, true, new babz(this));
            this.h = true;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        if (concurrentHashMap.containsKey(str)) {
            cqbd cqbdVarA3 = cqceVar.a();
            cqbdVarA3.I("Found cequint number in cache.");
            cqbdVarA3.D("number", str);
            cqbdVarA3.r();
            return (baca) concurrentHashMap.get(str);
        }
        if (!((Boolean) cczvVar.e()).booleanValue() && !((cqjy) this.f.b()).r && kxj.c(context, "com.cequint.ecid.CALLER_ID_EXTERNAL_LOOKUP_SMS") != 0) {
            cqbd cqbdVarB2 = cqceVar.b();
            cqbdVarB2.I("don't have permission");
            cqbdVarB2.I("com.cequint.ecid.CALLER_ID_EXTERNAL_LOOKUP_SMS");
            cqbdVarB2.r();
            return new baca();
        }
        Uri uri = d;
        String strStripSeparators = PhoneNumberUtils.stripSeparators(str);
        String[] strArr = {"system"};
        if (((cqjy) this.f.b()).r) {
            if (this.k == null) {
                this.k = new baca("Bank of Bart", Uri.parse("https://www.geekalerts.com/u/The-Simpsons-Bart-Simpson-Bust-Bank.jpg"), strStripSeparators);
            }
            bacaVar = this.k;
        } else {
            try {
                cursorQuery = context.getContentResolver().query(uri, null, strStripSeparators, strArr, null);
            } catch (SecurityException e2) {
                c.o("Security exception from Cequint provider, disabling Cequint.", e2);
                this.j = false;
            }
            try {
                if (cursorQuery != null) {
                    try {
                        if (!cursorQuery.moveToFirst()) {
                            cursor2 = cursorQuery;
                            cqceVar.m("Lookup No CequintCallerIdContact found.");
                            if (cursor2 != null) {
                            }
                            bacaVar = null;
                            break;
                        }
                        if ("1".equals(c(cursorQuery, cursorQuery.getColumnIndex("cid_pTempValue")))) {
                            try {
                                cqbd cqbdVarA4 = cqceVar.a();
                                cqbdVarA4.I("Cequint returned temp contact.");
                                cqbdVarA4.D("number", strStripSeparators);
                                cqbdVarA4.r();
                                bacaVar2 = new baca();
                                cursorQuery.close();
                            } catch (Throwable th2) {
                                th = th2;
                                cursor = cursorQuery;
                                if (cursor != null) {
                                    throw th;
                                }
                                try {
                                    cursor.close();
                                    throw th;
                                } catch (Throwable th3) {
                                    th.addSuppressed(th3);
                                    throw th;
                                }
                            }
                        } else {
                            String strC = c(cursorQuery, cursorQuery.getColumnIndex("cid_pCityName"));
                            String strC2 = c(cursorQuery, cursorQuery.getColumnIndex("cid_pStateName"));
                            String strC3 = c(cursorQuery, cursorQuery.getColumnIndex("cid_pStateAbbr"));
                            String strC4 = c(cursorQuery, cursorQuery.getColumnIndex("cid_pCountryName"));
                            String strC5 = c(cursorQuery, cursorQuery.getColumnIndex("cid_pCompany"));
                            String strC6 = c(cursorQuery, cursorQuery.getColumnIndex("cid_pName"));
                            String strC7 = c(cursorQuery, cursorQuery.getColumnIndex("cid_pFirstName"));
                            String strC8 = c(cursorQuery, cursorQuery.getColumnIndex("cid_pLastName"));
                            String strC9 = c(cursorQuery, cursorQuery.getColumnIndex("cid_pImage"));
                            String strC10 = c(cursorQuery, cursorQuery.getColumnIndex("cid_pLogo"));
                            String strC11 = c(cursorQuery, cursorQuery.getColumnIndex("cid_pDisplayName"));
                            String strC12 = c(cursorQuery, cursorQuery.getColumnIndex("cid_pNumber"));
                            if (TextUtils.isEmpty(strC11)) {
                                boolean zIsEmpty = TextUtils.isEmpty(strC7);
                                boolean zIsEmpty2 = TextUtils.isEmpty(strC8);
                                boolean zIsEmpty3 = TextUtils.isEmpty(strC5);
                                boolean zIsEmpty4 = TextUtils.isEmpty(strC6);
                                cursor2 = cursorQuery;
                                StringBuilder sb = new StringBuilder();
                                if (!zIsEmpty || !zIsEmpty2) {
                                    if (!zIsEmpty) {
                                        sb.append(strC7);
                                        if (!zIsEmpty2) {
                                            sb.append(" ");
                                        }
                                    }
                                    if (!zIsEmpty2) {
                                        sb.append(strC8);
                                    }
                                } else if (zIsEmpty3) {
                                    if (!zIsEmpty4) {
                                        sb.append(strC6);
                                    }
                                } else {
                                    sb.append(strC5);
                                }
                                string = sb.length() > 0 ? sb.toString() : null;
                            } else {
                                cursor2 = cursorQuery;
                                string = strC11;
                            }
                            if (TextUtils.isEmpty(string)) {
                                cqceVar.m("Skipping cequint with empty name.");
                            } else {
                                if (!TextUtils.isEmpty("WIRELESS CALLER\nUNKNOWN\nPRIVATE\nSKYPE CALLER\n")) {
                                    Iterator it = ejxk.b('\n').g("WIRELESS CALLER\nUNKNOWN\nPRIVATE\nSKYPE CALLER\n").iterator();
                                    while (it.hasNext()) {
                                        if (((String) it.next()).equalsIgnoreCase(string)) {
                                            cqbd cqbdVarA5 = cqceVar.a();
                                            cqbdVarA5.I("Skipping cequint with noInfo.");
                                            cqbdVarA5.A("contactName", string);
                                            cqbdVarA5.r();
                                        }
                                    }
                                }
                                String strQ = (!TextUtils.isEmpty(strC) || TextUtils.isEmpty(strC2)) ? (TextUtils.isEmpty(strC) || TextUtils.isEmpty(strC3)) ? !TextUtils.isEmpty(strC4) ? strC4 : null : a.q(strC3, strC, ", ") : strC2;
                                cqbd cqbdVarA6 = cqceVar.a();
                                cqbdVarA6.I("lookup");
                                cqbdVarA6.D("number", strStripSeparators);
                                cqbdVarA6.D("contactName", string);
                                cqbdVarA6.D("geoDescription", strQ);
                                cqbdVarA6.A("photoUrl", strC9);
                                cqbdVarA6.A("logoUrl", strC10);
                                cqbdVarA6.r();
                                if (!TextUtils.isEmpty(strC10) && (uriF = bxlf.f(Uri.parse(strC10), context)) != null) {
                                    strC10 = uriF.toString();
                                }
                                cqbd cqbdVarA7 = cqceVar.a();
                                cqbdVarA7.I("Returning new cequint lookup contact.");
                                cqbdVarA7.D("number", strStripSeparators);
                                cqbdVarA7.r();
                                if (strC9 != null) {
                                    Uri.parse(strC9);
                                }
                                bacaVar2 = new baca(string, strC10 == null ? null : Uri.parse(strC10), strC12);
                                cursor2.close();
                            }
                        }
                        bacaVar = bacaVar2;
                        cursor2.close();
                        bacaVar = null;
                        break;
                    } catch (Throwable th4) {
                        th = th4;
                        cursor = cursorQuery;
                        th = th;
                        if (cursor != null) {
                        }
                    }
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
        if (bacaVar != null && !bacaVar.d) {
            this.b.put(str, bacaVar);
        }
        return bacaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized boolean b(Context context) {
        if (!this.i) {
            this.i = true;
            this.j = d(context);
        }
        return this.j;
    }
}
