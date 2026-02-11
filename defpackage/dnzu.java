package defpackage;

import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dnzu extends dobm {
    public final Integer a;
    private final boolean b;
    private final boolean c;
    private final int d;
    private final boolean e;
    private final boolean f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dnzu() {
        this(false, 1023);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dobm
    public final int a() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dobm
    public final dofn b() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dobm
    public final boolean c() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dobm
    public final boolean d() {
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dobm
    public final boolean e() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dobm
    public final boolean f() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dobm
    public final boolean g() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ dnzu(boolean z, int i) {
        Integer num = (i & 1) != 0 ? 3 : null;
        boolean z2 = (i & 2) != 0;
        boolean z3 = (i & 4) != 0;
        int i2 = (i & 16) != 0 ? R.dimen.gifsticker_item_min_width : 0;
        boolean z4 = (i & 64) != 0;
        boolean z5 = (i & 512) == 0;
        this.a = num;
        this.b = z2;
        this.c = z3;
        this.d = i2;
        this.e = z4;
        this.f = z & z5;
    }

    @Override // defpackage.dobm
    public final void h() {
    }
}
