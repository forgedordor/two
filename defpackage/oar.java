package defpackage;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.util.SparseArray;
import j$.util.Objects;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
final class oar extends odm {
    private final oaw e;
    private final mdk f;
    private final mix g;
    private final mix h;
    private final oao i;
    private final oaq j;
    private final mau k;
    private boolean l;
    private long m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r12v4, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r16v1, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    public oar(mau mauVar, mau mauVar2, odx odxVar, obt obtVar, ekgb ekgbVar, oav oavVar, odh odhVar, ocv ocvVar, LogSessionId logSessionId) throws ocp {
        oav oavVar2;
        obo oboVar;
        mau mauVar3;
        oaq oaqVarB;
        odx odxVarA;
        super(mauVar, odhVar);
        mdr mdrVar = new mdr();
        ekfw ekfwVar = new ekfw();
        ekfwVar.j(ekgbVar);
        ekfwVar.h(mdrVar);
        oao oaoVar = new oao(ekfwVar.g());
        this.i = oaoVar;
        this.k = mauVar2;
        oaq oaqVarB2 = oaoVar.b(obtVar, mauVar2);
        mdk mdkVarA = oaoVar.a();
        mee.c(!mdkVarA.equals(mdk.a));
        mat matVar = new mat();
        String str = odxVar.b;
        if (str == null) {
            str = mauVar.o;
            mee.f(str);
        }
        matVar.c(str);
        matVar.F = mdkVarA.b;
        matVar.E = mdkVarA.c;
        matVar.G = mdkVarA.d;
        matVar.j = mauVar2.k;
        mau mauVar4 = new mau(matVar);
        mat matVar2 = new mat(mauVar4);
        matVar2.c(k(mauVar4, odhVar.b(1)));
        mau mauVar5 = new mau(matVar2);
        oat oatVar = (oat) oavVar;
        oav oavVar3 = oatVar.a;
        if (mauVar5.j == -1) {
            mat matVar3 = new mat(mauVar5);
            matVar3.h = 131072;
            mauVar5 = new mau(matVar3);
        }
        final String str2 = mauVar5.o;
        if (str2 == null) {
            throw obq.b(mauVar5, false);
        }
        MediaFormat mediaFormatB = mfi.b(mauVar5);
        ekgb ekgbVarF = ocf.f(str2);
        if (ekgbVarF.isEmpty()) {
            throw obq.a(mauVar5, "No audio media codec found");
        }
        MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) ekgbVarF.get(0);
        if (ekgbVarF.isEmpty()) {
            oboVar = null;
            oavVar2 = oavVar3;
        } else {
            final int i = mauVar5.H;
            oavVar2 = oavVar3;
            MediaCodecInfo mediaCodecInfo2 = (MediaCodecInfo) obq.c(ekgbVarF, new obn() { // from class: obl
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.obn
                public final int a(MediaCodecInfo mediaCodecInfo3) {
                    String str3 = str2;
                    int i2 = i;
                    return Math.abs(ocf.b(mediaCodecInfo3, str3, i2) - i2);
                }
            }).get(0);
            int iB = ocf.b(mediaCodecInfo2, str2, i);
            mat matVar4 = new mat(mauVar5);
            matVar4.F = iB;
            oboVar = new obo(mediaCodecInfo2, new mau(matVar4));
        }
        if (oboVar != null) {
            MediaCodecInfo mediaCodecInfo3 = oboVar.a;
            mau mauVar6 = oboVar.b;
            mediaFormatB = mfi.b(mauVar6);
            mediaCodecInfo = mediaCodecInfo3;
            mauVar3 = mauVar6;
        } else {
            mauVar3 = mauVar5;
        }
        if (Build.VERSION.SDK_INT >= 35 && logSessionId != null) {
            oet.a(mediaFormatB, logSessionId);
        }
        obe obeVar = new obe(((obq) oavVar2).a, mauVar3, mediaFormatB, mediaCodecInfo.getName(), false, null);
        oatVar.b = obeVar.c();
        this.e = obeVar;
        try {
            MediaFormat inputFormat = obeVar.b.getInputFormat();
            boolean z = obeVar.e;
            mdk mdkVar = new mdk(obe.j(inputFormat, z, obeVar.a.l));
            if (mdkVar.b != mdkVarA.b) {
                oaoVar.c();
                mdrVar.j(mdkVar.b);
                oaqVarB = oaoVar.b(obtVar, mauVar2);
                mdkVarA = oaoVar.a();
            } else {
                oaqVarB = oaqVarB2;
            }
            this.j = oaqVarB;
            this.f = mdkVarA;
            this.g = new mix(0);
            this.h = new mix(0);
            mau mauVar7 = obeVar.a;
            if (Objects.equals(mauVar4.o, mauVar7.o)) {
                odxVarA = odxVar;
            } else {
                odw odwVar = new odw(odxVar);
                odwVar.b(mauVar7.o);
                odxVarA = odwVar.a();
            }
            ocvVar.a(odxVarA);
        } catch (RuntimeException e) {
            mff.h(e);
            throw obeVar.k(e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final long h() {
        mdk mdkVar = this.f;
        return ((this.m / mdkVar.e) * 1000000) / mdkVar.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.odm
    public final void d() {
        this.i.c();
        this.e.f();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r16v0, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r16v1, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r16v11, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r16v12, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r25v0, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r25v1, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r25v10, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r25v9, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r5v20, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r5v21, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r5v25, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01e7 A[Catch: mdl -> 0x0278, TryCatch #2 {mdl -> 0x0278, blocks: (B:72:0x0192, B:74:0x019f, B:76:0x01ab, B:78:0x01c5, B:79:0x01d0, B:81:0x01da, B:83:0x01e7, B:85:0x01ee), top: B:157:0x0192 }] */
    @Override // defpackage.odm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final boolean g() throws mdl, ocp {
        long j;
        ByteBuffer byteBufferB;
        boolean z;
        boolean z2;
        obd obdVar;
        mdk mdkVar;
        long j2;
        ByteBuffer byteBuffer;
        int i;
        int i2;
        int i3;
        int i4;
        mdp mdpVar;
        long j3;
        mdk mdkVar2;
        oao oaoVar = this.i;
        long j4 = -9223372036854775807L;
        int i5 = -1;
        int i6 = 0;
        int i7 = 1;
        if (oaoVar.e) {
            j = -9223372036854775807L;
        } else {
            if (!oaoVar.d) {
                try {
                    obd obdVar2 = oaoVar.h;
                    mdk mdkVar3 = oaoVar.c;
                    mee.d(obdVar2.c.equals(mdk.a), "Audio mixer already configured.");
                    mee.a(true);
                    if (!mdi.a(mdkVar3)) {
                        throw new mdl("Can not mix to this AudioFormat.", mdkVar3);
                    }
                    obdVar2.c = mdkVar3;
                    obdVar2.d = (mdkVar3.b * 500) / 1000;
                    obdVar2.f = 0L;
                    int i8 = mjr.a;
                    obdVar2.e = new obb[]{obdVar2.a(0L), obdVar2.a(obdVar2.d)};
                    obdVar2.d();
                    oaoVar.d = true;
                } catch (mdl e) {
                    throw ocp.a(e, "Error while configuring mixer");
                }
            }
            oaoVar.e = true;
            int i9 = 0;
            while (true) {
                List list = oaoVar.a;
                if (i9 < list.size()) {
                    oan oanVar = (oan) list.get(i9);
                    if (oanVar.b != -1) {
                        j2 = j4;
                    } else {
                        oaq oaqVar = oanVar.a;
                        try {
                            oaqVar.d();
                            long j5 = oaqVar.c.get();
                            if (j5 == j4) {
                                oaoVar.e = false;
                            } else if (j5 != Long.MIN_VALUE) {
                                obdVar = oaoVar.h;
                                mdkVar = oaqVar.a;
                                obdVar.c();
                                obdVar.c();
                                mdk mdkVar4 = obdVar.c;
                                int i10 = mdkVar.b;
                                if (i10 != mdkVar4.b || !mdi.a(mdkVar) || !mdi.a(mdkVar4)) {
                                    break;
                                }
                                j2 = j4;
                                long jT = mgb.t(j5 - obdVar.f, i10);
                                int i11 = obdVar.b;
                                obdVar.b = i11 + 1;
                                obdVar.a.append(i11, new obc(mdkVar, mdp.b(mdkVar.c, obdVar.c.c), jT));
                                int i12 = mjr.a;
                                oanVar.b = i11;
                            }
                            j2 = j4;
                        } catch (mdl e2) {
                            throw ocp.a(e2, "Unhandled format while adding source " + oanVar.b);
                        }
                    }
                    i9++;
                    j4 = j2;
                } else {
                    j = j4;
                    if (!oaoVar.e) {
                        byteBufferB = mdm.a;
                        z = 0;
                        z2 = 1;
                    }
                }
            }
            throw new mdl("Can not add source. MixerFormat=".concat(String.valueOf(String.valueOf(obdVar.c))), mdkVar);
        }
        obd obdVar3 = oaoVar.h;
        if (!obdVar3.e()) {
            int i13 = 0;
            while (true) {
                List list2 = oaoVar.a;
                if (i13 >= list2.size()) {
                    break;
                }
                oan oanVar2 = (oan) list2.get(i13);
                int i14 = oanVar2.b;
                obdVar3.c();
                SparseArray sparseArray = obdVar3.a;
                if (mgb.U(sparseArray, i14)) {
                    oaq oaqVar2 = oanVar2.a;
                    if (!oaqVar2.g() && oaqVar2.b.isEmpty() && (oaqVar2.g == j ? oaqVar2.e || oaqVar2.f : oaqVar2.h && (oaqVar2.e || oaqVar2.f))) {
                        obdVar3.c();
                        obdVar3.j = Math.max(obdVar3.j, obdVar3.b(i14).a);
                        sparseArray.delete(i14);
                        oanVar2.b = i5;
                        oaoVar.g += i7;
                    } else {
                        try {
                            ByteBuffer byteBufferD = oaqVar2.d();
                            obdVar3.c();
                            if (byteBufferD.hasRemaining()) {
                                obc obcVarB = obdVar3.b(i14);
                                if (obcVarB.a < obdVar3.g) {
                                    int iRemaining = byteBufferD.remaining();
                                    mdk mdkVar5 = obcVarB.b;
                                    int i15 = i6;
                                    long jMin = Math.min(obcVarB.a + (iRemaining / mdkVar5.e), obdVar3.g);
                                    mdp mdpVar2 = obcVarB.c;
                                    if (mdpVar2.c) {
                                        obcVarB.a(byteBufferD, jMin);
                                        i4 = i13;
                                        i3 = i7;
                                        i2 = i15;
                                    } else {
                                        long j6 = obcVarB.a;
                                        i2 = i15;
                                        long j7 = obdVar3.h;
                                        if (j6 < j7) {
                                            obcVarB.a(byteBufferD, Math.min(jMin, j7));
                                            if (obcVarB.a != jMin) {
                                                obb[] obbVarArr = obdVar3.e;
                                                int length = obbVarArr.length;
                                                int i16 = i2;
                                                while (i16 < length) {
                                                    obb obbVar = obbVarArr[i16];
                                                    i3 = i7;
                                                    i = i14;
                                                    try {
                                                        long j8 = obcVarB.a;
                                                        i4 = i13;
                                                        ByteBuffer byteBuffer2 = byteBufferD;
                                                        long j9 = obbVar.c;
                                                        if (j8 < j9) {
                                                            mdpVar = mdpVar2;
                                                            int i17 = ((int) (j8 - obbVar.b)) * obdVar3.c.e;
                                                            ByteBuffer byteBuffer3 = obbVar.a;
                                                            byteBuffer3.position(byteBuffer3.position() + i17);
                                                            long jMin2 = Math.min(jMin, j9);
                                                            mdk mdkVar6 = obdVar3.c;
                                                            j3 = jMin;
                                                            mee.a(jMin2 >= obcVarB.a ? i3 : i2);
                                                            mdkVar2 = mdkVar5;
                                                            mdi.b(byteBuffer2, mdkVar2, byteBuffer3, mdkVar6, mdpVar, (int) (jMin2 - obcVarB.a), true);
                                                            obcVarB.a = jMin2;
                                                            byteBuffer3.reset();
                                                            if (obcVarB.a == j3) {
                                                                break;
                                                            }
                                                        } else {
                                                            j3 = jMin;
                                                            mdpVar = mdpVar2;
                                                            mdkVar2 = mdkVar5;
                                                        }
                                                        i16++;
                                                        byteBufferD = byteBuffer2;
                                                        mdkVar5 = mdkVar2;
                                                        mdpVar2 = mdpVar;
                                                        i14 = i;
                                                        i7 = i3;
                                                        i13 = i4;
                                                        jMin = j3;
                                                    } catch (mdl e3) {
                                                        e = e3;
                                                        throw ocp.a(e, a.e(i, "AudioGraphInput (sourceId=", ") reconfiguration"));
                                                    }
                                                }
                                            }
                                            i4 = i13;
                                        }
                                    }
                                }
                                i3 = i7;
                            }
                        } catch (mdl e4) {
                            e = e4;
                            i = i14;
                        }
                    }
                    i4 = i13;
                    i2 = i6;
                    i3 = i7;
                } else {
                    i4 = i13;
                    i2 = i6;
                    i3 = i7;
                }
                i13 = i4 + 1;
                i6 = i2;
                i7 = i3;
                i5 = -1;
                j = -9223372036854775807L;
            }
        }
        int i18 = i6;
        int i19 = i7;
        if (!oaoVar.f.hasRemaining()) {
            obdVar3.c();
            if (obdVar3.e()) {
                byteBuffer = mdm.a;
            } else {
                long jMin3 = obdVar3.i;
                SparseArray sparseArray2 = obdVar3.a;
                if (sparseArray2.size() == 0) {
                    jMin3 = Math.min(jMin3, obdVar3.j);
                }
                for (int i20 = i18 == true ? 1 : 0; i20 < sparseArray2.size(); i20++) {
                    jMin3 = Math.min(jMin3, ((obc) sparseArray2.valueAt(i20)).a);
                }
                if (jMin3 <= obdVar3.h) {
                    byteBuffer = mdm.a;
                } else {
                    obb obbVar2 = obdVar3.e[i18 == true ? 1 : 0];
                    long j10 = obbVar2.c;
                    long jMin4 = Math.min(jMin3, j10);
                    ByteBuffer byteBufferDuplicate = obbVar2.a.duplicate();
                    long j11 = obdVar3.h;
                    long j12 = obbVar2.b;
                    byteBufferDuplicate.position(((int) (j11 - j12)) * obdVar3.c.e).limit(((int) (jMin4 - j12)) * obdVar3.c.e);
                    ByteBuffer byteBufferOrder = byteBufferDuplicate.slice().order(ByteOrder.nativeOrder());
                    if (jMin4 == j10) {
                        obb[] obbVarArr2 = obdVar3.e;
                        obb obbVar3 = obbVarArr2[i19 == true ? 1 : 0];
                        obbVarArr2[i18 == true ? 1 : 0] = obbVar3;
                        obbVarArr2[i19 == true ? 1 : 0] = obdVar3.a(obbVar3.c);
                    }
                    obdVar3.h = jMin4;
                    obdVar3.d();
                    byteBufferOrder.remaining();
                    int i21 = mjr.a;
                    byteBuffer = byteBufferOrder;
                }
            }
            oaoVar.f = byteBuffer;
        }
        mdj mdjVar = oaoVar.b;
        if (mdjVar.h()) {
            if (oaoVar.e()) {
                mdjVar.d();
            } else {
                mdjVar.e(oaoVar.f);
            }
            byteBufferB = mdjVar.b();
            z = i18;
            z2 = i19;
        } else {
            byteBufferB = oaoVar.f;
            z = i18;
            z2 = i19;
        }
        oaw oawVar = this.e;
        mix mixVar = this.g;
        if (oawVar.h(mixVar)) {
            oao oaoVar2 = this.i;
            mdj mdjVar2 = oaoVar2.b;
            if (mdjVar2.h() ? mdjVar2.g() : oaoVar2.e()) {
                int i22 = mjr.a;
                ByteBuffer byteBuffer4 = mixVar.d;
                mee.f(byteBuffer4);
                mee.c(byteBuffer4.position() == 0 ? z2 : z);
                mixVar.f = h();
                mixVar.eQ(4);
                mixVar.i();
                oawVar.e(mixVar);
                return z;
            }
            if (byteBufferB.hasRemaining()) {
                ByteBuffer byteBuffer5 = mixVar.d;
                mee.f(byteBuffer5);
                int iLimit = byteBufferB.limit();
                byteBufferB.limit(Math.min(iLimit, byteBufferB.position() + byteBuffer5.capacity()));
                byteBuffer5.put(byteBufferB);
                mixVar.f = h();
                this.m += byteBuffer5.position();
                mixVar.a = z;
                mixVar.i();
                byteBufferB.limit(iLimit);
                oawVar.e(mixVar);
                return z2;
            }
        }
        return z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.odm
    protected final mau p() {
        return this.e.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.odm
    protected final mix q() {
        mix mixVar = this.h;
        oaw oawVar = this.e;
        mixVar.d = oawVar.d();
        if (mixVar.d == null) {
            return null;
        }
        MediaCodec.BufferInfo bufferInfoA = oawVar.a();
        mee.f(bufferInfoA);
        mixVar.f = bufferInfoA.presentationTimeUs;
        mixVar.a = 1;
        return mixVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.odm
    public final /* bridge */ /* synthetic */ ocx r(obt obtVar, mau mauVar, int i) {
        if (this.l) {
            return this.i.b(obtVar, mauVar);
        }
        this.l = true;
        mee.c(mauVar.equals(this.k));
        return this.j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.odm
    protected final void s() {
        this.e.i();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.odm
    protected final boolean t() {
        return this.e.g();
    }
}
