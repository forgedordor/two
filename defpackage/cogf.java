package defpackage;

import android.database.Cursor;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class cogf extends fcyz implements fdap {
    int a;
    final /* synthetic */ cogh b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cogf(cogh coghVar, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.b = coghVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00c2, code lost:
    
        if (r2.h(r5, r18) == r0) goto L26;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objHJ;
        Closeable closeable;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        try {
            if (i != 0) {
                if (i == 1) {
                    objHJ = obj;
                }
                return fctx.a;
            }
            cogh coghVar = this.b;
            ekrw ekrwVarH = cogh.a.h();
            ekrwVarH.X(eksq.a, "BugleTelephony");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/telephony/impl/telephonydatabaseupdate/TelephonyDatabaseUpdater", "queryTextPartsWithZeroOrNullCharsets", 417, "TelephonyDatabaseUpdater.kt")).q("Querying pdus for update");
            String str = String.format(Locale.US, "%s == '%s' AND (%s IS NULL OR %s == 0)", Arrays.copyOf(new Object[]{"ct", "text/plain", "chset", "chset"}, 4));
            str.getClass();
            fcyh fcyhVarB = auus.b(((egxv) coghVar.d.b()).b(cogh.c, cogh.b, str, null, null), coghVar.e);
            this.a = 1;
            objHJ = ((fdme) fcyhVarB).hJ(this);
            if (objHJ != fcylVar) {
            }
            return fcylVar;
            Cursor cursor = (Cursor) closeable;
            int count = cursor.getCount();
            ekrw ekrwVarH2 = cogh.a.h();
            ekrwVarH2.X(eksq.a, "BugleTelephony");
            ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/telephony/impl/telephonydatabaseupdate/TelephonyDatabaseUpdater", "processCharsets", 444, "TelephonyDatabaseUpdater.kt")).r("Found [%s] null or 0 valued charset values in the parts table", count);
            ArrayList arrayList = new ArrayList();
            while (cursor.moveToNext()) {
                String string = cursor.getString(0);
                string.getClass();
                arrayList.add(string);
            }
            fczl.a(closeable, null);
            cogh coghVar2 = this.b;
            this.a = 2;
        } finally {
        }
        closeable = (Closeable) objHJ;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new cogf(this.b, (fcxy) obj).b(fctx.a);
    }
}
