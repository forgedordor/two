package defpackage;

import android.content.Context;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fblh implements ejxr {
    private static final fblh a = new fblh();
    private final ejxr b = new ejxw(new fblj());

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean b(Context context) {
        return a.get().a(context);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean c(Context context) {
        return a.get().b(context);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: get()Ljava/lang/Object; */
    @Override // defpackage.ejxr
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final fbli get() {
        return (fbli) ((ejxw) this.b).a;
    }
}
