package defpackage;

import android.content.Context;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class mhu implements mhk {
    private final Context a;
    private final mhk b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public mhu(Context context) {
        mhx mhxVar = new mhx();
        this.a = context.getApplicationContext();
        this.b = mhxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: a()Lmhl; */
    @Override // defpackage.mhk
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final mhv a() {
        return new mhv(this.a, ((mhx) this.b).a());
    }
}
