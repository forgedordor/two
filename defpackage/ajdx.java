package defpackage;

import j$.util.DesugarCollections;
import j$.util.Map;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ajdx implements fdap {
    final /* synthetic */ int a;
    final /* synthetic */ int b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ajdx(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004b  */
    @Override // defpackage.fdap
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        ajcq ajcqVar = (ajcq) obj;
        Map mapUnmodifiableMap = DesugarCollections.unmodifiableMap(DesugarCollections.unmodifiableMap(((ajct) ajcqVar.instance).c));
        int i = this.a;
        ajcn ajcnVar = (ajcn) Map.EL.getOrDefault(mapUnmodifiableMap, Integer.valueOf(i), ajcn.a);
        int i2 = ajcnVar.d;
        int i3 = ajcnVar.f;
        ajcl ajclVar = (ajcl) ajcnVar.toBuilder();
        int i4 = this.b;
        boolean z = i3 != i4;
        boolean z2 = i2 == 0;
        if (z2) {
            if (z2) {
                ajclVar.copyOnWrite();
                ajcn ajcnVar2 = (ajcn) ajclVar.instance;
                ajcnVar2.b |= 1;
                ajcnVar2.d = i4;
            }
            if (z) {
                ajclVar.copyOnWrite();
                ajcn ajcnVar3 = (ajcn) ajclVar.instance;
                ajcnVar3.b |= 4;
                ajcnVar3.f = i4;
            }
            evsn evsnVarBuild = ajclVar.build();
            evsnVarBuild.getClass();
            ajcqVar.a(i, (ajcn) evsnVarBuild);
        } else if (z) {
            z = true;
            if (z2) {
            }
            if (z) {
            }
            evsn evsnVarBuild2 = ajclVar.build();
            evsnVarBuild2.getClass();
            ajcqVar.a(i, (ajcn) evsnVarBuild2);
        }
        return fctx.a;
    }
}
