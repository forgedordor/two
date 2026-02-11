package defpackage;

import java.util.ArrayList;
import java.util.concurrent.Callable;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class asou implements cdfg {
    public final eygg a;
    private final eosc b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public asou(eosc eoscVar, eygg eyggVar) {
        this.b = eoscVar;
        this.a = eyggVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cdfg
    public final /* synthetic */ eiju b() {
        return cdfd.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cdfg
    public final /* synthetic */ eiju c() {
        return cdfd.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cdfg
    public final eiju d() {
        return eijx.g(new Callable() { // from class: asot
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                ArrayList arrayList = new ArrayList();
                elul elulVarH = ((ajhd) this.a.a.b()).h("last_rbm_active_event_time_millis");
                boolean z = elulVarH == elul.EVENT_AGE_WITHIN_1_DAY;
                boolean z2 = z || elulVarH == elul.EVENT_AGE_1_TO_7_DAYS;
                cdew cdewVar = new cdew();
                cdewVar.b("IsRbm1DA");
                cdewVar.c(String.valueOf(z));
                arrayList.add(cdewVar.a());
                cdew cdewVar2 = new cdew();
                cdewVar2.b("IsRbm7DA");
                cdewVar2.c(String.valueOf(z2));
                arrayList.add(cdewVar2.a());
                return arrayList;
            }
        }, this.b);
    }
}
