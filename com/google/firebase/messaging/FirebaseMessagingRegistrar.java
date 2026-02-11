package com.google.firebase.messaging;

import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import defpackage.dbgu;
import defpackage.erzj;
import defpackage.esbz;
import defpackage.esca;
import defpackage.escc;
import defpackage.escf;
import defpackage.escr;
import defpackage.esfi;
import defpackage.esft;
import defpackage.esgt;
import defpackage.eshc;
import defpackage.eslh;
import defpackage.esli;
import java.util.Arrays;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes5.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x003e: CONSTRUCTOR 
      (wrap:erzj:0x0009: CHECK_CAST (erzj) (wrap:java.lang.Object:0x0004: INVOKE (r10v0 escc), (wrap:java.lang.Class:0x0000: CONST_CLASS  A[WRAPPED] (LINE:1) erzj.class) INTERFACE call: escc.e(java.lang.Class):java.lang.Object A[MD:(java.lang.Class):java.lang.Object (m), WRAPPED] (LINE:5)))
      (wrap:esgt:0x0012: CHECK_CAST (esgt) (wrap:java.lang.Object:0x000d: INVOKE (r10v0 escc), (wrap:java.lang.Class:0x000b: CONST_CLASS  A[WRAPPED] (LINE:12) esgt.class) INTERFACE call: escc.e(java.lang.Class):java.lang.Object A[MD:(java.lang.Class):java.lang.Object (m), WRAPPED] (LINE:14)))
      (wrap:esgu:0x001a: INVOKE (r10v0 escc), (wrap:java.lang.Class:0x0018: CONST_CLASS  A[WRAPPED] (LINE:25) esli.class) INTERFACE call: escc.b(java.lang.Class):esgu A[MD:(java.lang.Class):esgu (m), WRAPPED] (LINE:27))
      (wrap:esgu:0x001e: INVOKE (r10v0 escc), (wrap:java.lang.Class:0x0016: CONST_CLASS  A[WRAPPED] (LINE:23) esft.class) INTERFACE call: escc.b(java.lang.Class):esgu A[MD:(java.lang.Class):esgu (m), WRAPPED] (LINE:31))
      (wrap:eshc:0x0027: CHECK_CAST (eshc) (wrap:java.lang.Object:0x0022: INVOKE (r10v0 escc), (wrap:java.lang.Class:0x0014: CONST_CLASS  A[WRAPPED] (LINE:21) eshc.class) INTERFACE call: escc.e(java.lang.Class):java.lang.Object A[MD:(java.lang.Class):java.lang.Object (m), WRAPPED] (LINE:35)))
      (wrap:dbgu:0x0030: CHECK_CAST (dbgu) (wrap:java.lang.Object:0x002b: INVOKE (r10v0 escc), (wrap:java.lang.Class:0x0029: CONST_CLASS  A[WRAPPED] (LINE:42) dbgu.class) INTERFACE call: escc.e(java.lang.Class):java.lang.Object A[MD:(java.lang.Class):java.lang.Object (m), WRAPPED] (LINE:44)))
      (wrap:esfi:0x0039: CHECK_CAST (esfi) (wrap:java.lang.Object:0x0034: INVOKE (r10v0 escc), (wrap:java.lang.Class:0x0032: CONST_CLASS  A[WRAPPED] (LINE:51) esfi.class) INTERFACE call: escc.e(java.lang.Class):java.lang.Object A[MD:(java.lang.Class):java.lang.Object (m), WRAPPED] (LINE:53)))
     A[MD:(erzj, esgt, esgu, esgu, eshc, dbgu, esfi):void (m)] (LINE:63) call: com.google.firebase.messaging.FirebaseMessaging.<init>(erzj, esgt, esgu, esgu, eshc, dbgu, esfi):void type: CONSTRUCTOR */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(escc esccVar) {
        return new FirebaseMessaging((erzj) esccVar.e(erzj.class), (esgt) esccVar.e(esgt.class), esccVar.b(esli.class), esccVar.b(esft.class), (eshc) esccVar.e(eshc.class), (dbgu) esccVar.e(dbgu.class), (esfi) esccVar.e(esfi.class));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<esca<?>> getComponents() {
        esbz esbzVarB = esca.b(FirebaseMessaging.class);
        esbzVarB.a = LIBRARY_NAME;
        esbzVarB.b(new escr(erzj.class, 1, 0));
        esbzVarB.b(new escr(esgt.class, 0, 0));
        esbzVarB.b(new escr(esli.class, 0, 1));
        esbzVarB.b(new escr(esft.class, 0, 1));
        esbzVarB.b(new escr(dbgu.class, 0, 0));
        esbzVarB.b(new escr(eshc.class, 1, 0));
        esbzVarB.b(new escr(esfi.class, 1, 0));
        esbzVarB.c = new escf() { // from class: esjh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.escf
            public final Object a(escc esccVar) {
                return FirebaseMessagingRegistrar.lambda$getComponents$0(esccVar);
            }
        };
        esbzVarB.c();
        return Arrays.asList(esbzVarB.a(), eslh.a(LIBRARY_NAME, "23.3.2_1p"));
    }
}
