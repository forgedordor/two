package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Optional;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cmdn implements ehaw {
    final /* synthetic */ cmdo a;
    private final AtomicBoolean b = new AtomicBoolean(false);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cmdn(cmdo cmdoVar) {
        this.a = cmdoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehaw
    public final /* synthetic */ egyk a() {
        return cmdo.a;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.ehaw
    public final ListenableFuture b() throws IOException {
        if (!((Boolean) ((cczi) cmdd.a.get()).e()).booleanValue()) {
            eiju eijuVarE = eijx.e(Optional.of(new cmdb()));
            eijuVarE.getClass();
            return eijuVarE;
        }
        if (!this.b.getAndSet(true)) {
            cmdo cmdoVar = this.a;
            eieu eieuVarH = eiiy.h("ScreenDetectionListener.loadData.initialRegistration");
            try {
                auvw.k(cmdoVar.d, null, null, new cmdm(cmdoVar, null), 3);
                fczl.a(eieuVarH, null);
            } finally {
            }
        }
        eiju eijuVarE2 = eijx.e(Optional.ofNullable(this.a.e.get()));
        eijuVarE2.getClass();
        return eijuVarE2;
    }
}
