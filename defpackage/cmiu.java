package defpackage;

import android.content.Context;
import java.io.IOException;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cmiu implements cmiv {
    private final fcsu a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cmiu(Context context, fcsu fcsuVar) {
        context.getClass();
        fcsuVar.getClass();
        this.a = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.cmiv
    public final void a(Set set) throws IOException {
        set.getClass();
        eieu eieuVarH = eiiy.h("DittoRegistrationHandler#handleSimLoaded");
        try {
            ((bvit) this.a.b()).j();
            fczl.a(eieuVarH, null);
        } finally {
        }
    }

    @Override // defpackage.cmiv
    public final /* synthetic */ void b(Set set) {
    }
}
