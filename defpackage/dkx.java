package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class dkx extends jbi {
    public dko a;
    public float b;
    public iiy c;
    public ikp d;
    public final ies e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dkx(float f, iiy iiyVar, ikp ikpVar) {
        this.b = f;
        this.c = iiyVar;
        this.d = ikpVar;
        ies iesVarD = ifb.d(new fdap() { // from class: dkw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Failed to insert an additional move for type inference into block B:70:0x02a6 */
            /* JADX DEBUG: Multi-variable search result rejected for r7v17, resolved type: imu */
            /* JADX DEBUG: Multi-variable search result rejected for r7v18, resolved type: imu */
            /* JADX DEBUG: Multi-variable search result rejected for r7v19, resolved type: imu */
            /* JADX DEBUG: Multi-variable search result rejected for r7v20, resolved type: imu */
            /* JADX DEBUG: Multi-variable search result rejected for r7v21, resolved type: imu */
            /* JADX DEBUG: Multi-variable search result rejected for r7v29, resolved type: imu */
            /* JADX DEBUG: Multi-variable search result rejected for r7v30, resolved type: imu */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:56:0x01a7  */
            @Override // defpackage.fdap
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invoke(Object obj) throws Throwable {
                byte[] bArr;
                iit iitVar;
                int i;
                long j;
                imu imuVar;
                imu imuVar2;
                imu imuVar3;
                imt imtVar;
                float f2;
                float f3;
                long jA;
                iew iewVar = (iew) obj;
                dkx dkxVar = this.a;
                if (kin.d(iewVar, dkxVar.b) < 0.0f || ihz.b(iewVar.a()) <= 0.0f) {
                    return iewVar.p(new fdap() { // from class: dkq
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj2) {
                            ((imw) obj2).p();
                            return fctx.a;
                        }
                    });
                }
                final float fMin = Math.min(kir.b(dkxVar.b, 0.0f) ? 1.0f : (float) Math.ceil(kin.d(iewVar, dkxVar.b)), (float) Math.ceil(ihz.b(iewVar.a()) / 2.0f));
                final float f4 = fMin / 2.0f;
                long jFloatToRawIntBits = Float.floatToRawIntBits(f4);
                long jFloatToRawIntBits2 = Float.floatToRawIntBits(f4);
                float fIntBitsToFloat = Float.intBitsToFloat((int) (iewVar.a() >> 32)) - fMin;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (iewVar.a() & 4294967295L)) - fMin;
                long jFloatToRawIntBits3 = Float.floatToRawIntBits(fIntBitsToFloat);
                long jFloatToRawIntBits4 = Float.floatToRawIntBits(fIntBitsToFloat2);
                float f5 = fMin + fMin;
                boolean z = true;
                boolean z2 = f5 > ihz.b(iewVar.a());
                ijz ijzVarA = dkxVar.d.a(iewVar.a(), iewVar.q(), iewVar);
                if (!(ijzVarA instanceof ijw)) {
                    final long j2 = (jFloatToRawIntBits << 32) | (jFloatToRawIntBits2 & 4294967295L);
                    final long j3 = (jFloatToRawIntBits4 & 4294967295L) | (jFloatToRawIntBits3 << 32);
                    if (!(ijzVarA instanceof ijy)) {
                        boolean z3 = z2;
                        if (!(ijzVarA instanceof ijx)) {
                            throw new fctg();
                        }
                        final iiy iiyVar2 = dkxVar.c;
                        if (z3) {
                            j2 = 0;
                        } else {
                            z = false;
                        }
                        final long j4 = j2;
                        final long jA2 = z ? iewVar.a() : j3;
                        final ina indVar = z ? inc.a : new ind(fMin, 0.0f, 0, 0, 30);
                        return iewVar.p(new fdap() { // from class: dkp
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj2) {
                                imw imwVar = (imw) obj2;
                                imwVar.p();
                                imy.i(imwVar, iiyVar2, j4, jA2, 0.0f, indVar, 0, 104);
                                return fctx.a;
                            }
                        });
                    }
                    final iiy iiyVar3 = dkxVar.c;
                    ihw ihwVar = ((ijy) ijzVarA).a;
                    if (ihx.c(ihwVar)) {
                        final long j5 = ihwVar.e;
                        final ind indVar2 = new ind(fMin, 0.0f, 0, 0, 30);
                        final boolean z4 = z2;
                        return iewVar.p(new fdap() { // from class: dks
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj2) throws Throwable {
                                imt imtVar2;
                                long j6;
                                imw imwVar = (imw) obj2;
                                imwVar.p();
                                long j7 = j5;
                                iiy iiyVar4 = iiyVar3;
                                if (z4) {
                                    imy.j(imwVar, iiyVar4, 0L, 0L, j7, null, 246);
                                } else {
                                    float f6 = f4;
                                    if (Float.intBitsToFloat((int) (j7 >> 32)) < f6) {
                                        float f7 = fMin;
                                        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (imwVar.b() >> 32)) - f7;
                                        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (imwVar.b() & 4294967295L)) - f7;
                                        imt imtVarT = imwVar.t();
                                        long jA3 = imtVarT.a();
                                        imtVarT.b().l();
                                        try {
                                            imtVarT.c.b(f7, f7, fIntBitsToFloat3, fIntBitsToFloat4, 0);
                                            j6 = jA3;
                                            imtVar2 = imtVarT;
                                            try {
                                                imy.j(imwVar, iiyVar4, 0L, 0L, j7, null, 246);
                                                imtVar2.b().j();
                                                imtVar2.h(j6);
                                            } catch (Throwable th) {
                                                th = th;
                                                imtVar2.b().j();
                                                imtVar2.h(j6);
                                                throw th;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            imtVar2 = imtVarT;
                                            j6 = jA3;
                                        }
                                    } else {
                                        ind indVar3 = indVar2;
                                        imy.j(imwVar, iiyVar4, j2, j3, dkr.a(j7, f6), indVar3, 208);
                                    }
                                }
                                return fctx.a;
                            }
                        });
                    }
                    boolean z5 = z2;
                    if (dkxVar.a == null) {
                        bArr = null;
                        dkxVar.a = new dko(null);
                    } else {
                        bArr = null;
                    }
                    dko dkoVar = dkxVar.a;
                    dkoVar.getClass();
                    final ikd ikdVarA = dkoVar.a();
                    ikdVarA.k();
                    ikdVarA.t(ihwVar);
                    if (!z5) {
                        iik iikVar = new iik(bArr);
                        iikVar.t(new ihw(fMin, fMin, ihwVar.b() - fMin, ihwVar.a() - fMin, dkr.a(ihwVar.e, fMin), dkr.a(ihwVar.f, fMin), dkr.a(ihwVar.g, fMin), dkr.a(ihwVar.h, fMin)));
                        ikdVarA.q(ikdVarA, iikVar, 0);
                    }
                    return iewVar.p(new fdap() { // from class: dkt
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj2) {
                            imw imwVar = (imw) obj2;
                            imwVar.p();
                            imy.m(imwVar, ikdVarA, iiyVar3, 0.0f, null, 60);
                            return fctx.a;
                        }
                    });
                }
                final iiy iiyVar4 = dkxVar.c;
                final ijw ijwVar = (ijw) ijzVarA;
                if (z2) {
                    return iewVar.p(new fdap() { // from class: dku
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj2) {
                            imw imwVar = (imw) obj2;
                            imwVar.p();
                            imy.m(imwVar, ijwVar.a, iiyVar4, 0.0f, null, 60);
                            return fctx.a;
                        }
                    });
                }
                if (iiyVar4 instanceof ikt) {
                    long j6 = ((ikt) iiyVar4).a;
                    iitVar = new iit(ijg.f(ije.d(j6), ije.c(j6), ije.b(j6), 1.0f, ije.f(j6)), 5);
                    i = 1;
                } else {
                    iitVar = null;
                    i = 0;
                }
                ikd ikdVar = ijwVar.a;
                final ihu ihuVarB = ikdVar.b();
                if (dkxVar.a == null) {
                    dkxVar.a = new dko(null);
                }
                dko dkoVar2 = dkxVar.a;
                dkoVar2.getClass();
                ikd ikdVarA2 = dkoVar2.a();
                ikdVarA2.k();
                ikdVarA2.s(ihuVarB);
                ikdVarA2.q(ikdVarA2, ikdVar, 0);
                final fdci fdciVar = new fdci();
                float f6 = ihuVarB.d;
                float f7 = ihuVarB.b;
                float fCeil = (float) Math.ceil(f6 - f7);
                float f8 = ihuVarB.e;
                float f9 = ihuVarB.c;
                int i2 = i;
                long j7 = ((int) fCeil) << 32;
                long jCeil = ((int) Math.ceil(f8 - f9)) & 4294967295L;
                dko dkoVar3 = dkxVar.a;
                dkoVar3.getClass();
                ijp ijpVar = dkoVar3.a;
                ijb ijbVarB = dkoVar3.b;
                ijq ijqVar = ijpVar != null ? new ijq(ijpVar.a()) : null;
                if (ijqVar == null || !ijq.b(ijqVar.a, 0)) {
                    if (!ijq.a(i2, ijpVar != null ? new ijq(ijpVar.a()) : null)) {
                        z = false;
                    }
                }
                long j8 = j7 | jCeil;
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        if (ijpVar != null && ijbVarB != null) {
                                            j = j8;
                                            if (Float.intBitsToFloat((int) (iewVar.a() >> 32)) <= ijpVar.c()) {
                                                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (iewVar.a() & 4294967295L));
                                                float fB = ijpVar.b();
                                                imuVar = ijpVar;
                                                if (fIntBitsToFloat3 > fB || !z) {
                                                }
                                            }
                                            imuVar2 = dkoVar3.c;
                                            if (imuVar2 == null) {
                                                imuVar2 = new imu();
                                                dkoVar3.c = imuVar2;
                                            }
                                            long jD = kjh.d(j);
                                            kji kjiVarQ = iewVar.q();
                                            ims imsVar = imuVar2.a;
                                            kio kioVar = imsVar.a;
                                            kji kjiVar = imsVar.b;
                                            imuVar3 = imuVar2;
                                            ijb ijbVar = imsVar.c;
                                            long j9 = imsVar.d;
                                            imsVar.a = iewVar;
                                            imsVar.b = kjiVarQ;
                                            imsVar.c = ijbVarB;
                                            imsVar.d = jD;
                                            ijbVarB.l();
                                            imuVar3.r(ije.a, 0L, (126 & 4) != 0 ? imy.c(imuVar3.b(), 0L) : jD, (126 & 8) != 0 ? 1.0f : 0.0f, (126 & 16) != 0 ? inc.a : null, (126 & 32) != 0 ? null : null, (126 & 64) != 0 ? 3 : 0);
                                            float f10 = -f7;
                                            float f11 = -f9;
                                            imtVar = imuVar3.b;
                                            imv imvVar = imtVar.c;
                                            imvVar.e(f10, f11);
                                            f2 = -f11;
                                            f3 = -f10;
                                            imy.m(imuVar3, ikdVar, iiyVar4, 0.0f, new ind(f5, 0.0f, 0, 0, 30), 52);
                                            float fIntBitsToFloat4 = (Float.intBitsToFloat((int) (imy.b(imuVar3) >> 32)) + 1.0f) / Float.intBitsToFloat((int) (imy.b(imuVar3) >> 32));
                                            ijb ijbVar2 = ijbVarB;
                                            float fIntBitsToFloat5 = (Float.intBitsToFloat((int) (imy.b(imuVar3) & 4294967295L)) + 1.0f) / Float.intBitsToFloat((int) (imy.b(imuVar3) & 4294967295L));
                                            ijp ijpVar2 = imuVar;
                                            long jA3 = imy.a(imuVar3);
                                            jA = imtVar.a();
                                            imtVar.b().l();
                                            imvVar.d(fIntBitsToFloat4, fIntBitsToFloat5, jA3);
                                            imy.m(imuVar3, ikdVarA2, iiyVar4, 0.0f, null, 28);
                                            imtVar.b().j();
                                            imtVar.h(jA);
                                            imuVar3.b.c.e(f3, f2);
                                            ijbVar2.j();
                                            ims imsVar2 = imuVar3.a;
                                            imsVar2.a = kioVar;
                                            imsVar2.b = kjiVar;
                                            imsVar2.c = ijbVar;
                                            imsVar2.d = j9;
                                            ijpVar2.d();
                                            fdciVar.a = ijpVar2;
                                            final iit iitVar2 = iitVar;
                                            final long j10 = j;
                                            return iewVar.p(new fdap() { // from class: dkv
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.fdap
                                                public final Object invoke(Object obj2) {
                                                    imw imwVar = (imw) obj2;
                                                    imwVar.p();
                                                    imv imvVar2 = imwVar.t().c;
                                                    ihu ihuVar = ihuVarB;
                                                    float f12 = ihuVar.b;
                                                    float f13 = ihuVar.c;
                                                    imvVar2.e(f12, f13);
                                                    ijf ijfVar = iitVar2;
                                                    float f14 = -f13;
                                                    float f15 = -f12;
                                                    try {
                                                        imy.k(imwVar, (ijp) fdciVar.a, j10, 0L, 0.0f, ijfVar, 0, 890);
                                                        imwVar.t().c.e(f15, f14);
                                                        return fctx.a;
                                                    } catch (Throwable th) {
                                                        imwVar.t().c.e(f15, f14);
                                                        throw th;
                                                    }
                                                }
                                            });
                                        }
                                        j = j8;
                                        imy.m(imuVar3, ikdVarA2, iiyVar4, 0.0f, null, 28);
                                        imtVar.b().j();
                                        imtVar.h(jA);
                                        imuVar3.b.c.e(f3, f2);
                                        ijbVar2.j();
                                        ims imsVar22 = imuVar3.a;
                                        imsVar22.a = kioVar;
                                        imsVar22.b = kjiVar;
                                        imsVar22.c = ijbVar;
                                        imsVar22.d = j9;
                                        ijpVar2.d();
                                        fdciVar.a = ijpVar2;
                                        final ijf iitVar22 = iitVar;
                                        final long j102 = j;
                                        return iewVar.p(new fdap() { // from class: dkv
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.fdap
                                            public final Object invoke(Object obj2) {
                                                imw imwVar = (imw) obj2;
                                                imwVar.p();
                                                imv imvVar2 = imwVar.t().c;
                                                ihu ihuVar = ihuVarB;
                                                float f12 = ihuVar.b;
                                                float f13 = ihuVar.c;
                                                imvVar2.e(f12, f13);
                                                ijf ijfVar = iitVar22;
                                                float f14 = -f13;
                                                float f15 = -f12;
                                                try {
                                                    imy.k(imwVar, (ijp) fdciVar.a, j102, 0L, 0.0f, ijfVar, 0, 890);
                                                    imwVar.t().c.e(f15, f14);
                                                    return fctx.a;
                                                } catch (Throwable th) {
                                                    imwVar.t().c.e(f15, f14);
                                                    throw th;
                                                }
                                            }
                                        });
                                    } catch (Throwable th) {
                                        th = th;
                                        imtVar.b().j();
                                        imtVar.h(jA);
                                        throw th;
                                    }
                                    imvVar.d(fIntBitsToFloat4, fIntBitsToFloat5, jA3);
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                                float fIntBitsToFloat42 = (Float.intBitsToFloat((int) (imy.b(imuVar3) >> 32)) + 1.0f) / Float.intBitsToFloat((int) (imy.b(imuVar3) >> 32));
                                ijb ijbVar22 = ijbVarB;
                                float fIntBitsToFloat52 = (Float.intBitsToFloat((int) (imy.b(imuVar3) & 4294967295L)) + 1.0f) / Float.intBitsToFloat((int) (imy.b(imuVar3) & 4294967295L));
                                ijp ijpVar22 = imuVar;
                                long jA32 = imy.a(imuVar3);
                                jA = imtVar.a();
                                imtVar.b().l();
                            } catch (Throwable th3) {
                                th = th3;
                                imuVar.b.c.e(f3, f2);
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            imuVar = imuVar3;
                            imuVar.b.c.e(f3, f2);
                            throw th;
                        }
                        imy.m(imuVar3, ikdVar, iiyVar4, 0.0f, new ind(f5, 0.0f, 0, 0, 30), 52);
                    } catch (Throwable th5) {
                        th = th5;
                        imuVar = imuVar3;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    imuVar = imuVar3;
                }
                ijp ijpVarA = ijr.a((int) (j >> 32), (int) (j & 4294967295L), i2);
                dkoVar3.a = ijpVarA;
                ijbVarB = iid.b(ijpVarA);
                dkoVar3.b = ijbVarB;
                imuVar = ijpVarA;
                imuVar2 = dkoVar3.c;
                if (imuVar2 == null) {
                }
                long jD2 = kjh.d(j);
                kji kjiVarQ2 = iewVar.q();
                ims imsVar3 = imuVar2.a;
                kio kioVar2 = imsVar3.a;
                kji kjiVar2 = imsVar3.b;
                imuVar3 = imuVar2;
                ijb ijbVar3 = imsVar3.c;
                long j92 = imsVar3.d;
                imsVar3.a = iewVar;
                imsVar3.b = kjiVarQ2;
                imsVar3.c = ijbVarB;
                imsVar3.d = jD2;
                ijbVarB.l();
                imuVar3.r(ije.a, 0L, (126 & 4) != 0 ? imy.c(imuVar3.b(), 0L) : jD2, (126 & 8) != 0 ? 1.0f : 0.0f, (126 & 16) != 0 ? inc.a : null, (126 & 32) != 0 ? null : null, (126 & 64) != 0 ? 3 : 0);
                float f102 = -f7;
                float f112 = -f9;
                imtVar = imuVar3.b;
                imv imvVar2 = imtVar.c;
                imvVar2.e(f102, f112);
                f2 = -f112;
                f3 = -f102;
            }
        });
        N(iesVarD);
        this.e = iesVarD;
    }
}
