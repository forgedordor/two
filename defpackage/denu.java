package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class denu extends dcjn implements dcfx {
    private final Status b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public denu(DataHolder dataHolder) {
        super(dataHolder);
        this.b = new Status(dataHolder.f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Possible override for method dcjn.a()V */
    @Override // defpackage.dcfx
    public final Status a() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dcjn
    protected final /* bridge */ /* synthetic */ Object f(int i, int i2) {
        return new dere(this.a, i, i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dcjn
    protected final String g() {
        return "path";
    }
}
