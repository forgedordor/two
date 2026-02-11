package com.google.firebase.installations;

import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import defpackage.erzj;
import defpackage.esbz;
import defpackage.esca;
import defpackage.escc;
import defpackage.escf;
import defpackage.escr;
import defpackage.esfp;
import defpackage.esfq;
import defpackage.esfr;
import defpackage.eshb;
import defpackage.eshc;
import defpackage.eslh;
import java.util.Arrays;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes5.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0010: CONSTRUCTOR 
      (wrap:erzj:0x0008: CHECK_CAST (erzj) (wrap:java.lang.Object:0x0004: INVOKE (r3v0 escc), (wrap:java.lang.Class:0x0000: CONST_CLASS  A[WRAPPED] (LINE:1) erzj.class) INTERFACE call: escc.e(java.lang.Class):java.lang.Object A[MD:(java.lang.Class):java.lang.Object (m), WRAPPED] (LINE:5)))
      (wrap:esgu:0x000c: INVOKE (r3v0 escc), (wrap:java.lang.Class:0x000a: CONST_CLASS  A[WRAPPED] (LINE:11) esfr.class) INTERFACE call: escc.b(java.lang.Class):esgu A[MD:(java.lang.Class):esgu (m), WRAPPED] (LINE:13))
     A[MD:(erzj, esgu):void (m)] (LINE:17) call: eshb.<init>(erzj, esgu):void type: CONSTRUCTOR */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ eshc lambda$getComponents$0(escc esccVar) {
        return new eshb((erzj) esccVar.e(erzj.class), esccVar.b(esfr.class));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<esca<?>> getComponents() {
        esbz esbzVarB = esca.b(eshc.class);
        esbzVarB.b(new escr(erzj.class, 1, 0));
        esbzVarB.b(new escr(esfr.class, 0, 1));
        esbzVarB.c = new escf() { // from class: eshe
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.escf
            public final Object a(escc esccVar) {
                return FirebaseInstallationsRegistrar.lambda$getComponents$0(esccVar);
            }
        };
        return Arrays.asList(esbzVarB.a(), esca.d(new esfq(), esfp.class), eslh.a("fire-installations", "17.0.2_1p"));
    }
}
