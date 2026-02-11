package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dlvl {
    public static final /* synthetic */ int c = 0;
    private static final ekrg d = ekrg.c("com/google/android/libraries/compose/attachments/resolver/MetadataCursorFactory");
    private static final List e;
    public final Context a;
    public final fdjx b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        fctd.a(dlve.a);
        e = fcva.g(dlvo.b, dlvo.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dlvl(Context context, fdjx fdjxVar) {
        context.getClass();
        fdjxVar.getClass();
        this.a = context;
        this.b = fdjxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v10, resolved type: android.database.Cursor */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x007f, code lost:
    
        ((defpackage.ekrd) r7.h().h("com/google/android/libraries/compose/attachments/resolver/MetadataCursorFactory", "repeatQueryWithStrategy", 205, "MetadataCursorFactory.kt")).I("%s; cursor obtained at quality %s with projection %s", r12, r4, new defpackage.dlvn(r6));
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x009a, code lost:
    
        return new defpackage.dlvd(r8);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final dlvd b(dlvp dlvpVar, String str, boolean z, fdap fdapVar) throws Throwable {
        String[] strArrA;
        Iterator it = e.iterator();
        while (true) {
            if (!it.hasNext()) {
                return null;
            }
            dlvo dlvoVar = (dlvo) it.next();
            try {
                strArrA = dlvpVar.a(dlvoVar);
                try {
                    ekrg ekrgVar = d;
                    ((ekrd) ekrgVar.g().h("com/google/android/libraries/compose/attachments/resolver/MetadataCursorFactory", "repeatQueryWithStrategy", 163, "MetadataCursorFactory.kt")).I("%s; trying quality %s with projection %s", str, dlvoVar, new dlvn(strArrA));
                    Cursor cursor = (Cursor) fdapVar.invoke(new dlvn(strArrA));
                    if (cursor != 0) {
                        if (!z) {
                            break;
                        }
                        if (cursor.moveToFirst()) {
                            dlvnVar = cursor;
                        } else {
                            cursor.close();
                        }
                        if (dlvnVar != null) {
                            break;
                        }
                        ((ekrd) ekrgVar.e().h("com/google/android/libraries/compose/attachments/resolver/MetadataCursorFactory", "repeatQueryWithStrategy", 195, "MetadataCursorFactory.kt")).I("%s; moveToFirst failed for cursor for quality %s with projection %s", str, dlvoVar, new dlvn(strArrA));
                    } else {
                        ((ekrd) ekrgVar.e().h("com/google/android/libraries/compose/attachments/resolver/MetadataCursorFactory", "repeatQueryWithStrategy", 184, "MetadataCursorFactory.kt")).I("%s; null cursor for quality %s with projection %s", str, dlvoVar, new dlvn(strArrA));
                    }
                } catch (Throwable th) {
                    th = th;
                    if (th instanceof CancellationException) {
                        throw th;
                    }
                    ((ekrd) ((ekrd) d.j()).g(th).h("com/google/android/libraries/compose/attachments/resolver/MetadataCursorFactory", "repeatQueryWithStrategy", 172, "MetadataCursorFactory.kt")).I("%s; query failed at quality %s with projection %s", str, dlvoVar, strArrA != null ? new dlvn(strArrA) : null);
                }
            } catch (Throwable th2) {
                th = th2;
                strArrA = null;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object a(Uri uri, dlvp dlvpVar, fcxy fcxyVar) {
        return fdin.a(this.b.hE(), new dlvk(this, dlvpVar, uri, null), fcxyVar);
    }
}
