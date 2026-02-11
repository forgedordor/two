package defpackage;

import android.database.Cursor;
import android.net.Uri;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class aofq {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/api/messaging/selfidentity/contactfetcher/ContactUtilBasedSelfContactFetcher");
    private final cqiz b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aofq(cqiz cqizVar) {
        cqizVar.getClass();
        this.b = cqizVar;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d A[Catch: all -> 0x0036, TRY_LEAVE, TryCatch #1 {all -> 0x0036, blocks: (B:5:0x000d, B:7:0x0013, B:8:0x002d), top: B:20:0x000d, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final aofr a() {
        aofr aofrVar;
        try {
            Cursor cursorA = this.b.f().a();
            if (cursorA != null) {
                try {
                    if (cursorA.moveToFirst()) {
                        String string = cursorA.getString(1);
                        string.getClass();
                        Uri uri = Uri.parse(cursorA.getString(2));
                        uri.getClass();
                        aofrVar = new aofr(string, uri);
                    } else {
                        aofrVar = new aofr(null);
                    }
                } finally {
                }
            }
            fczl.a(cursorA, null);
            return aofrVar;
        } catch (Exception e) {
            ((ekrd) ((ekrd) a.i()).g(e).h("com/google/android/apps/messaging/shared/api/messaging/selfidentity/contactfetcher/ContactUtilBasedSelfContactFetcher", "getSelfParticipantProperties", 30, "ContactUtilBasedSelfContactFetcher.kt")).q("failed to get SelfParticipantProperties from self profile");
            return new aofr(null);
        }
    }
}
