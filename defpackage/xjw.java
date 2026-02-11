package defpackage;

import android.view.View;
import com.google.android.apps.messaging.R;
import j$.util.Optional;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xjw implements xhr {
    public final fcsu b;
    private final fctc c;
    private final int d;
    private final dowz e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public xjw(@apnu fcsu fcsuVar, final fcsu fcsuVar2, xhj xhjVar) {
        fcsuVar.getClass();
        this.b = fcsuVar;
        this.c = fctd.a(new fdae() { // from class: xju
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                Optional optional;
                Object objB = this.b.b();
                objB.getClass();
                fcsu fcsuVar3 = true != ((Boolean) objB).booleanValue() ? null : fcsuVar2;
                if (fcsuVar3 == null || (optional = (Optional) fcsuVar3.b()) == null) {
                    return null;
                }
                return (xgc) fdct.b(optional);
            }
        });
        this.d = R.string.selfie_gif_shortcut_title;
        this.e = new dowz(R.drawable.ic_selfie_gif, new dowy(xhjVar.a(R.color.selfie_gif_shortcut_background), new dpxb(R.color.selfie_gif_shortcut_icon_tint)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final xgc d() {
        return (xgc) this.c.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.xhr
    public final int a() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.xhr
    public final dowz b() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.xhr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(View view, fcxy fcxyVar) throws Throwable {
        xjv xjvVar;
        if (fcxyVar instanceof xjv) {
            xjvVar = (xjv) fcxyVar;
            int i = xjvVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                xjvVar.c = i - Integer.MIN_VALUE;
            } else {
                xjvVar = new xjv(this, fcxyVar);
            }
        }
        Object objA = xjvVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = xjvVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            xgc xgcVarD = d();
            if (xgcVarD != null) {
                xjvVar.c = 1;
                objA = xgcVarD.a(2, xjvVar);
                if (objA == fcylVar) {
                    return fcylVar;
                }
            }
            return new xho((char[]) null);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(objA);
        if (((Boolean) objA).booleanValue()) {
            return new xhp(null);
        }
        return new xho((char[]) null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.xhr
    public final List e() {
        return fcva.b(dngy.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.xhr
    public final boolean f() {
        return d() != null;
    }
}
