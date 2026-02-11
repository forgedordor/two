package defpackage;

import android.content.Context;

/* compiled from: PG */
/* loaded from: classes4.dex */
public abstract class dvcw {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dvcw d(Context context, String str) {
        return new dvcx(context.getPackageName(), str);
    }

    public abstract String a();

    public abstract String b();

    public abstract void c();

    public abstract void e();
}
