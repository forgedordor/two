package defpackage;

import com.google.android.libraries.abuse.hades.tartarus.core.TartarusKt;
import java.io.Closeable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dhyg implements Closeable, dhyr {
    private final dhzn a;
    private final dhtx b = new dhtx(false);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dhyg(dhzn dhznVar) {
        this.a = dhznVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dhyr
    public final dhtx a() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:374:0x08e0  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x09f3  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x0a21  */
    @Override // defpackage.dhyr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final dhyq b(dhuu dhuuVar, List list, List list2) throws dhvf {
        dhvp dhvpVar;
        List arrayList;
        List arrayList2;
        dhwg dhwgVarA;
        m mVarB;
        String strG;
        f fVarA;
        int iD;
        f fVarA2;
        int iD2;
        int iD3;
        int iD4;
        dhvd dhvdVar;
        int i;
        Iterator it;
        int i2;
        int iB;
        String str;
        int i3;
        fcww fcwwVar;
        Iterator it2;
        int i4;
        int iB2;
        int iB3;
        fcww fcwwVar2;
        int i5;
        int i6;
        int iB4;
        int iB5;
        int i7;
        int i8;
        int iB6;
        int i9;
        int i10;
        int iB7;
        fcww fcwwVar3;
        int i11;
        long j;
        int i12;
        Number numberValueOf;
        int i13;
        int iB8;
        int iA;
        int iA2;
        int i14;
        int iB9;
        int i15;
        int iB10;
        int i16;
        int i17;
        int iB11;
        fcww fcwwVar4;
        int i18;
        int iB12;
        int iB13;
        int iB14;
        int iB15;
        int iC;
        int i19;
        int i20;
        int iB16;
        fcxe fcxeVar = new fcxe();
        fcxeVar.putAll(dhuuVar.a);
        Map mapB = fcwa.b(fcxeVar);
        eslo esloVar = new eslo(50);
        List list3 = dhsr.a;
        String str2 = "/internal/moirai_default/1";
        int iB17 = dhsr.b(esloVar, "/internal/moirai_default/1");
        byte[] bArr = null;
        fcww fcwwVar5 = new fcww((byte[]) null);
        Iterator it3 = mapB.entrySet().iterator();
        while (true) {
            int i21 = 2;
            int i22 = 1;
            if (!it3.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it3.next();
            int i23 = 8;
            String str3 = (String) entry.getKey();
            sbn sbnVar = (sbn) entry.getValue();
            int iB18 = fdbq.f(str3, str2) ? iB17 : dhsr.b(esloVar, str3);
            fcxe fcxeVar2 = new fcxe();
            for (dhsq dhsqVar : dhsr.a) {
                sbnVar.getClass();
                Object objInvoke = dhsqVar.b.invoke(sbnVar);
                if (objInvoke != null) {
                    fcxeVar2.put(Integer.valueOf(dhsqVar.a), objInvoke);
                }
            }
            Map mapB2 = fcwa.b(fcxeVar2);
            fcww fcwwVar6 = new fcww(bArr);
            Iterator it4 = mapB2.entrySet().iterator();
            while (it4.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it4.next();
                int iIntValue = ((Number) entry2.getKey()).intValue();
                sbn sbnVar2 = (sbn) entry2.getValue();
                if ((sbnVar2.b & i22) != 0) {
                    sdi sdiVar = sbnVar2.c;
                    if (sdiVar == null) {
                        sdiVar = sdi.a;
                    }
                    sdiVar.getClass();
                    if ((sdiVar.b & i21) != 0) {
                        sbt sbtVar = sdiVar.d;
                        if (sbtVar == null) {
                            sbtVar = sbt.a;
                        }
                        sbtVar.getClass();
                        int iA3 = (sbtVar.b & i22) != 0 ? esloVar.a(sbtVar.c) : 0;
                        int iA4 = (sbtVar.b & i21) != 0 ? esloVar.a(sbtVar.d) : 0;
                        esloVar.o(i21);
                        esloVar.t(i22, iA4);
                        esloVar.t(0, iA3);
                        iB14 = esloVar.b();
                    } else {
                        iB14 = 0;
                    }
                    if ((sdiVar.b & i22) != 0) {
                        sbr sbrVar = sdiVar.c;
                        if (sbrVar == null) {
                            sbrVar = sbr.a;
                        }
                        sbrVar.getClass();
                        int iA5 = (sbrVar.b & i22) != 0 ? esloVar.a(sbrVar.c) : 0;
                        esloVar.o(i22);
                        esloVar.t(0, iA5);
                        iB15 = esloVar.b();
                    } else {
                        iB15 = 0;
                    }
                    if ((sdiVar.b & 4) != 0) {
                        sby sbyVar = sdiVar.e;
                        if (sbyVar == null) {
                            sbyVar = sby.a;
                        }
                        sbyVar.getClass();
                        iC = dhsr.c(sbyVar, esloVar);
                    } else {
                        iC = 0;
                    }
                    if ((sdiVar.b & 8) != 0) {
                        sca scaVar = sdiVar.f;
                        if (scaVar == null) {
                            scaVar = sca.a;
                        }
                        scaVar.getClass();
                        evtg<sby> evtgVar = scaVar.b;
                        evtgVar.getClass();
                        it = it3;
                        ArrayList arrayList3 = new ArrayList(fcva.p(evtgVar, 10));
                        for (sby sbyVar2 : evtgVar) {
                            sbyVar2.getClass();
                            arrayList3.add(Integer.valueOf(dhsr.c(sbyVar2, esloVar)));
                        }
                        int[] iArrAC = fcva.aC(arrayList3);
                        int length = iArrAC.length;
                        esloVar.p(4, length, 4);
                        while (true) {
                            length--;
                            if (length < 0) {
                                break;
                            }
                            esloVar.i(iArrAC[length]);
                        }
                        int iC2 = esloVar.c();
                        i19 = 1;
                        esloVar.o(1);
                        i20 = 0;
                        esloVar.t(0, iC2);
                        iB16 = esloVar.b();
                    } else {
                        it = it3;
                        i19 = i22;
                        i20 = 0;
                        iB16 = 0;
                    }
                    esloVar.o(7);
                    esloVar.t(6, i20);
                    esloVar.t(5, i20);
                    i2 = 4;
                    esloVar.t(4, iB16);
                    esloVar.t(3, iC);
                    esloVar.t(2, iB14);
                    esloVar.t(i19, i20);
                    esloVar.t(i20, iB15);
                    iB = esloVar.b();
                } else {
                    it = it3;
                    i2 = 4;
                    iB = 0;
                }
                if ((sbnVar2.b & i2) != 0) {
                    sdo sdoVar = sbnVar2.e;
                    if (sdoVar == null) {
                        sdoVar = sdo.a;
                    }
                    sdoVar.getClass();
                    if ((sdoVar.b & 1) != 0) {
                        sdc sdcVar = sdoVar.c;
                        if (sdcVar == null) {
                            sdcVar = sdc.a;
                        }
                        sdcVar.getClass();
                        int iA6 = (sdcVar.b & 1) != 0 ? esloVar.a(sdcVar.c) : 0;
                        int iA7 = (sdcVar.b & 2) != 0 ? esloVar.a(sdcVar.d) : 0;
                        int iA8 = (sdcVar.b & 4) != 0 ? esloVar.a(sdcVar.e) : 0;
                        evtg evtgVar2 = sdcVar.f;
                        evtgVar2.getClass();
                        str = str2;
                        it2 = it4;
                        ArrayList arrayList4 = new ArrayList(fcva.p(evtgVar2, 10));
                        Iterator it5 = evtgVar2.iterator();
                        while (it5.hasNext()) {
                            sdb sdbVar = (sdb) it5.next();
                            sdbVar.getClass();
                            int iA9 = (sdbVar.b & 1) != 0 ? esloVar.a(sdbVar.c) : 0;
                            Iterator it6 = it5;
                            evsx evsxVar = sdbVar.d;
                            evsxVar.getClass();
                            int[] iArrAC2 = fcva.aC(evsxVar);
                            int i24 = iB17;
                            int length2 = iArrAC2.length;
                            esloVar.p(4, length2, 4);
                            while (true) {
                                length2--;
                                if (length2 < 0) {
                                    break;
                                }
                                esloVar.h(iArrAC2[length2]);
                            }
                            int iC3 = esloVar.c();
                            if ((sdbVar.b & 2) != 0) {
                                sda sdaVar = sdbVar.e;
                                if (sdaVar == null) {
                                    sdaVar = sda.a;
                                }
                                sdaVar.getClass();
                                fcwwVar4 = fcwwVar5;
                                i18 = 1;
                                if (sdaVar.b == 1) {
                                    scy scyVar = (scy) sdaVar.c;
                                    scyVar.getClass();
                                    evsw evswVar = scyVar.b;
                                    evswVar.getClass();
                                    float[] fArrAB = fcva.aB(evswVar);
                                    int length3 = fArrAB.length;
                                    esloVar.p(4, length3, 4);
                                    while (true) {
                                        length3--;
                                        if (length3 < 0) {
                                            break;
                                        }
                                        esloVar.g(fArrAB[length3]);
                                    }
                                    int iC4 = esloVar.c();
                                    i18 = 1;
                                    esloVar.o(1);
                                    h.a(esloVar, iC4);
                                    iB13 = esloVar.b();
                                } else {
                                    iB13 = 0;
                                }
                                esloVar.o(i18);
                                esloVar.t(0, iB13);
                                iB12 = esloVar.b();
                            } else {
                                fcwwVar4 = fcwwVar5;
                                i18 = 1;
                                iB12 = 0;
                            }
                            esloVar.o(3);
                            esloVar.t(2, iB12);
                            esloVar.t(i18, iC3);
                            esloVar.t(0, iA9);
                            arrayList4.add(Integer.valueOf(esloVar.b()));
                            it5 = it6;
                            iB17 = i24;
                            fcwwVar5 = fcwwVar4;
                        }
                        i3 = iB17;
                        fcwwVar = fcwwVar5;
                        int[] iArrAC3 = fcva.aC(arrayList4);
                        int length4 = iArrAC3.length;
                        esloVar.p(4, length4, 4);
                        while (true) {
                            length4--;
                            if (length4 < 0) {
                                break;
                            }
                            esloVar.i(iArrAC3[length4]);
                        }
                        int iC5 = esloVar.c();
                        esloVar.o(5);
                        esloVar.t(4, 0);
                        esloVar.t(3, iC5);
                        i14 = 2;
                        esloVar.t(2, iA8);
                        esloVar.t(1, iA7);
                        esloVar.t(0, iA6);
                        iB9 = esloVar.b();
                    } else {
                        str = str2;
                        i3 = iB17;
                        fcwwVar = fcwwVar5;
                        it2 = it4;
                        i14 = 2;
                        iB9 = 0;
                    }
                    if ((sdoVar.b & i14) != 0) {
                        scs scsVar = sdoVar.d;
                        if (scsVar == null) {
                            scsVar = scs.a;
                        }
                        scsVar.getClass();
                        int iA10 = (scsVar.b & 1) != 0 ? esloVar.a(scsVar.c) : 0;
                        int iA11 = (scsVar.b & 2) != 0 ? esloVar.a(scsVar.d) : 0;
                        int i25 = scsVar.b;
                        boolean z = (i25 & 4) != 0 ? scsVar.e : false;
                        boolean z2 = (i25 & 8) != 0 ? scsVar.f : false;
                        i15 = 4;
                        esloVar.o(4);
                        esloVar.t(1, iA11);
                        esloVar.t(0, iA10);
                        esloVar.q(3, z2);
                        esloVar.q(2, z);
                        iB10 = esloVar.b();
                    } else {
                        i15 = 4;
                        iB10 = 0;
                    }
                    if ((sdoVar.b & i15) != 0) {
                        scu scuVar = sdoVar.e;
                        if (scuVar == null) {
                            scuVar = scu.a;
                        }
                        scuVar.getClass();
                        i16 = 1;
                        int iA12 = (scuVar.b & 1) != 0 ? esloVar.a(scuVar.c) : 0;
                        esloVar.o(1);
                        i17 = 0;
                        esloVar.t(0, iA12);
                        iB11 = esloVar.b();
                    } else {
                        i16 = 1;
                        i17 = 0;
                        iB11 = 0;
                    }
                    esloVar.o(5);
                    esloVar.t(i17, iB9);
                    esloVar.t(i16, iB10);
                    i4 = 2;
                    esloVar.t(2, iB11);
                    iB2 = esloVar.b();
                } else {
                    str = str2;
                    i3 = iB17;
                    fcwwVar = fcwwVar5;
                    it2 = it4;
                    i4 = 2;
                    iB2 = 0;
                }
                if ((sbnVar2.b & i4) != 0) {
                    sdl sdlVar = sbnVar2.d;
                    if (sdlVar == null) {
                        sdlVar = sdl.a;
                    }
                    sdlVar.getClass();
                    if ((sdlVar.b & 1) != 0) {
                        scq scqVar = sdlVar.c;
                        if (scqVar == null) {
                            scqVar = scq.a;
                        }
                        scqVar.getClass();
                        evss evssVar = scqVar.b;
                        evssVar.getClass();
                        double[] dArrAA = fcva.aA(evssVar);
                        int length5 = dArrAA.length;
                        int i26 = i23;
                        esloVar.p(i26, length5, i26);
                        while (true) {
                            length5--;
                            if (length5 < 0) {
                                break;
                            }
                            esloVar.f(dArrAA[length5]);
                        }
                        int iC6 = esloVar.c();
                        evtg evtgVar3 = scqVar.c;
                        evtgVar3.getClass();
                        ArrayList arrayList5 = new ArrayList(fcva.p(evtgVar3, 10));
                        Iterator<E> it7 = evtgVar3.iterator();
                        while (it7.hasNext()) {
                            arrayList5.add(Integer.valueOf(esloVar.a((String) it7.next())));
                        }
                        int[] iArrAC4 = fcva.aC(arrayList5);
                        int length6 = iArrAC4.length;
                        esloVar.p(4, length6, 4);
                        while (true) {
                            length6--;
                            if (length6 < 0) {
                                break;
                            }
                            esloVar.i(iArrAC4[length6]);
                        }
                        int iC7 = esloVar.c();
                        i13 = 2;
                        esloVar.o(2);
                        esloVar.t(1, iC7);
                        esloVar.t(0, iC6);
                        iB8 = esloVar.b();
                    } else {
                        i13 = 2;
                        iB8 = 0;
                    }
                    if ((sdlVar.b & i13) != 0) {
                        scm scmVar = sdlVar.d;
                        if (scmVar == null) {
                            scmVar = scm.a;
                        }
                        scmVar.getClass();
                        evss evssVar2 = scmVar.b;
                        evssVar2.getClass();
                        int iC8 = g.c(esloVar, fcva.aA(evssVar2));
                        evtg evtgVar4 = scmVar.c;
                        evtgVar4.getClass();
                        ArrayList arrayList6 = new ArrayList(fcva.p(evtgVar4, 10));
                        Iterator<E> it8 = evtgVar4.iterator();
                        while (it8.hasNext()) {
                            arrayList6.add(Integer.valueOf(esloVar.a((String) it8.next())));
                        }
                        iA = g.a(esloVar, iC8, g.b(esloVar, fcva.aC(arrayList6)));
                    } else {
                        iA = 0;
                    }
                    if ((sdlVar.b & 4) != 0) {
                        sco scoVar = sdlVar.e;
                        if (scoVar == null) {
                            scoVar = sco.a;
                        }
                        scoVar.getClass();
                        evss evssVar3 = scoVar.b;
                        evssVar3.getClass();
                        int iC9 = g.c(esloVar, fcva.aA(evssVar3));
                        evtg evtgVar5 = scoVar.c;
                        evtgVar5.getClass();
                        ArrayList arrayList7 = new ArrayList(fcva.p(evtgVar5, 10));
                        Iterator<E> it9 = evtgVar5.iterator();
                        while (it9.hasNext()) {
                            arrayList7.add(Integer.valueOf(esloVar.a((String) it9.next())));
                        }
                        iA2 = g.a(esloVar, iC9, g.b(esloVar, fcva.aC(arrayList7)));
                    } else {
                        iA2 = 0;
                    }
                    esloVar.o(3);
                    esloVar.t(2, iA2);
                    esloVar.t(1, iA);
                    esloVar.t(0, iB8);
                    iB3 = esloVar.b();
                } else {
                    iB3 = 0;
                }
                if ((sbnVar2.b & 8) != 0) {
                    sdf sdfVar = sbnVar2.f;
                    if (sdfVar == null) {
                        sdfVar = sdf.a;
                    }
                    sdfVar.getClass();
                    if ((sdfVar.b & 1) != 0) {
                        sck sckVar = sdfVar.c;
                        if (sckVar == null) {
                            sckVar = sck.a;
                        }
                        sckVar.getClass();
                        evtg<scj> evtgVar6 = sckVar.b;
                        evtgVar6.getClass();
                        ArrayList arrayList8 = new ArrayList(fcva.p(evtgVar6, 10));
                        for (scj scjVar : evtgVar6) {
                            scjVar.getClass();
                            if ((scjVar.b & 1) != 0) {
                                numberValueOf = Float.valueOf(scjVar.c);
                                i12 = 0;
                            } else {
                                i12 = 0;
                                numberValueOf = 0;
                            }
                            float fFloatValue = numberValueOf.floatValue();
                            esloVar.o(1);
                            if (fFloatValue != 0.0d) {
                                esloVar.g(fFloatValue);
                                esloVar.n(i12);
                            }
                            arrayList8.add(Integer.valueOf(esloVar.b()));
                        }
                        int[] iArrAC5 = fcva.aC(arrayList8);
                        int length7 = iArrAC5.length;
                        esloVar.p(4, length7, 4);
                        while (true) {
                            length7--;
                            if (length7 < 0) {
                                break;
                            }
                            esloVar.i(iArrAC5[length7]);
                        }
                        int iC10 = esloVar.c();
                        esloVar.o(1);
                        esloVar.t(0, iC10);
                        iB5 = esloVar.b();
                    } else {
                        iB5 = 0;
                    }
                    if ((sdfVar.b & 2) != 0) {
                        scg scgVar = sdfVar.d;
                        if (scgVar == null) {
                            scgVar = scg.a;
                        }
                        scgVar.getClass();
                        int i27 = scgVar.b;
                        if ((i27 & 1) != 0) {
                            int iA13 = scd.a(scgVar.c);
                            if (iA13 == 0) {
                                iA13 = 1;
                            }
                            i9 = iA13 - 1;
                        } else {
                            i9 = 0;
                        }
                        if ((i27 & 2) != 0) {
                            int iA14 = scf.a(scgVar.d);
                            if (iA14 == 0) {
                                iA14 = 1;
                            }
                            i10 = iA14 - 1;
                        } else {
                            i10 = 0;
                        }
                        int iA15 = (i27 & 4) != 0 ? esloVar.a(scgVar.e) : 0;
                        int i28 = scgVar.b;
                        int i29 = (i28 & 8) != 0 ? scgVar.f : 0;
                        int i30 = (i28 & 16) != 0 ? scgVar.g : 0;
                        if ((i28 & 32) != 0) {
                            sbw sbwVar = scgVar.h;
                            if (sbwVar == null) {
                                sbwVar = sbw.a;
                            }
                            sbwVar.getClass();
                            int i31 = sbwVar.b;
                            if ((i31 & 1) != 0) {
                                fcwwVar3 = fcwwVar6;
                                i11 = i31;
                                j = sbwVar.c;
                            } else {
                                fcwwVar3 = fcwwVar6;
                                i11 = i31;
                                j = 0;
                            }
                            int i32 = (i11 & 2) != 0 ? sbwVar.d : 0;
                            fcwwVar2 = fcwwVar3;
                            esloVar.o(2);
                            i5 = iB18;
                            if (j != 0) {
                                esloVar.l(8, 0);
                                ByteBuffer byteBuffer = esloVar.a;
                                int i33 = esloVar.b - 8;
                                esloVar.b = i33;
                                byteBuffer.putLong(i33, j);
                                esloVar.n(0);
                            }
                            i7 = 1;
                            esloVar.s(1, i32);
                            iB7 = esloVar.b();
                        } else {
                            fcwwVar2 = fcwwVar6;
                            i5 = iB18;
                            i7 = 1;
                            iB7 = 0;
                        }
                        esloVar.o(6);
                        esloVar.t(5, iB7);
                        esloVar.s(4, i30);
                        esloVar.s(3, i29);
                        i8 = 2;
                        esloVar.t(2, iA15);
                        esloVar.r(i7, (byte) i10);
                        i6 = 0;
                        esloVar.r(0, (byte) i9);
                        iB6 = esloVar.b();
                    } else {
                        fcwwVar2 = fcwwVar6;
                        i5 = iB18;
                        i6 = 0;
                        i7 = 1;
                        i8 = 2;
                        iB6 = 0;
                    }
                    esloVar.o(i8);
                    esloVar.t(i7, iB6);
                    esloVar.t(i6, iB5);
                    iB4 = esloVar.b();
                } else {
                    fcwwVar2 = fcwwVar6;
                    i5 = iB18;
                    i6 = 0;
                    iB4 = 0;
                }
                esloVar.o(10);
                esloVar.t(9, i6);
                esloVar.t(8, i6);
                esloVar.t(7, i6);
                esloVar.t(6, i6);
                esloVar.t(5, i6);
                esloVar.t(4, iB4);
                esloVar.t(3, iB2);
                esloVar.t(2, iB3);
                esloVar.t(i6, iB);
                int iB19 = esloVar.b();
                esloVar.o(3);
                esloVar.t(2, iB19);
                esloVar.s(1, iIntValue);
                iB18 = i5;
                esloVar.t(i6, iB18);
                fcww fcwwVar7 = fcwwVar2;
                fcwwVar7.add(Integer.valueOf(esloVar.b()));
                fcwwVar6 = fcwwVar7;
                it3 = it;
                str2 = str;
                it4 = it2;
                iB17 = i3;
                fcwwVar5 = fcwwVar;
                i23 = 8;
                i22 = 1;
                i21 = 2;
            }
            fcww fcwwVar8 = fcwwVar5;
            fcwwVar8.addAll(fcva.a(fcwwVar6));
            fcwwVar5 = fcwwVar8;
            it3 = it3;
            str2 = str2;
            bArr = null;
        }
        int i34 = iB17;
        int[] iArrAC6 = fcva.aC(fcva.a(fcwwVar5));
        int length8 = iArrAC6.length;
        esloVar.p(4, length8, 4);
        while (true) {
            length8--;
            if (length8 < 0) {
                break;
            }
            esloVar.i(iArrAC6[length8]);
        }
        int iC11 = esloVar.c();
        esloVar.o(2);
        esloVar.t(1, iC11);
        esloVar.t(0, i34);
        int iB20 = esloVar.b();
        esloVar.l(esloVar.c, 4);
        esloVar.i(iB20);
        esloVar.a.position(esloVar.b);
        ByteBuffer byteBuffer2 = esloVar.a;
        byteBuffer2.getClass();
        b bVar = new b();
        byteBuffer2.order(ByteOrder.LITTLE_ENDIAN);
        bVar.h(byteBuffer2.getInt(byteBuffer2.position()) + byteBuffer2.position(), byteBuffer2);
        dhzn dhznVar = this.a;
        if (dhznVar.b) {
            throw new dhvf(10, 17, "runtime has been previously closed", null, null, 56);
        }
        int i35 = dhzm.a;
        long j2 = dhznVar.a;
        dhzl dhzlVarA = TartarusKt.a(bVar);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(TartarusKt.j(j2, dhzlVarA.a, dhzlVarA.b));
        byteBufferWrap.getClass();
        c cVar = new c();
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        cVar.h(byteBufferWrap.getInt(byteBufferWrap.position()) + byteBufferWrap.position(), byteBufferWrap);
        d dVar = new d();
        int iD5 = cVar.d(4);
        if (iD5 != 0) {
            int iC12 = cVar.c(iD5 + cVar.a);
            ByteBuffer byteBuffer3 = cVar.b;
            byteBuffer3.getClass();
            dVar.h(iC12, byteBuffer3);
        } else {
            dVar = null;
        }
        if (dVar != null) {
            int iD6 = dVar.d(6);
            String str4 = "UNKNOWN";
            if (iD6 != 0 && (i = dVar.b.getInt(iD6 + dVar.a)) != 0) {
                if (i == 1) {
                    str4 = "NONE";
                } else if (i == 19) {
                    str4 = "PHISHING";
                } else if (i == 22) {
                    str4 = "SUSPICIOUS";
                }
            }
            int iD7 = dVar.d(4);
            byte b = iD7 != 0 ? dVar.b.get(iD7 + dVar.a) : (byte) 0;
            dhvpVar = new dhvp(str4, b == 0 ? dhun.a : b == 1 ? dhun.b : b == 2 ? dhun.c : b == 5 ? dhun.f : dhun.d, 4);
        } else {
            dhvpVar = null;
        }
        int iD8 = cVar.d(6);
        String strG2 = iD8 != 0 ? cVar.g(iD8 + cVar.a) : null;
        k kVarA = cVar.a();
        if (kVarA != null) {
            fddq fddqVarR = fddu.r(0, kVarA.a());
            arrayList = new ArrayList();
            fcvy it10 = fddqVarR.iterator();
            while (((fddp) it10).a) {
                j jVarB = kVarA.b(it10.a());
                if (jVarB == null || jVarB.a() != 2) {
                    dhvdVar = null;
                } else {
                    l lVar = new l();
                    int iD9 = jVarB.d(8);
                    if (iD9 != 0) {
                        int iC13 = jVarB.c(iD9 + jVarB.a);
                        ByteBuffer byteBuffer4 = jVarB.b;
                        byteBuffer4.getClass();
                        lVar.h(iC13, byteBuffer4);
                    } else {
                        lVar = null;
                    }
                    if (lVar != null) {
                        int iD10 = lVar.d(4);
                        String strG3 = iD10 != 0 ? lVar.g(iD10 + lVar.a) : null;
                        int iD11 = lVar.d(6);
                        String strG4 = iD11 != 0 ? lVar.g(iD11 + lVar.a) : null;
                        int iD12 = lVar.d(8);
                        double d = iD12 != 0 ? lVar.b.getDouble(iD12 + lVar.a) : 0.0d;
                        if (strG3 == null) {
                            strG3 = "";
                        }
                        if (strG4 == null) {
                            strG4 = "";
                        }
                        dhvdVar = new dhvd(strG3, strG4, d);
                    }
                }
                if (dhvdVar != null) {
                    arrayList.add(dhvdVar);
                }
            }
        } else {
            arrayList = fcvo.a;
        }
        k kVarA2 = cVar.a();
        if (kVarA2 != null) {
            fddq fddqVarR2 = fddu.r(0, kVarA2.a());
            arrayList2 = new ArrayList();
            fcvy it11 = fddqVarR2.iterator();
            while (((fddp) it11).a) {
                j jVarB2 = kVarA2.b(it11.a());
                if (jVarB2 == null) {
                    dhwgVarA = null;
                } else {
                    byte bA = jVarB2.a();
                    if (bA == 1) {
                        m mVarB2 = jVarB2.b();
                        if (mVarB2 != null) {
                            e eVarA = mVarB2.a();
                            fddq fddqVarR3 = fddu.r(0, (eVarA == null || (iD4 = eVarA.d(6)) == 0) ? 0 : eVarA.f(iD4));
                            LinkedHashMap linkedHashMap = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(fddqVarR3, 10)), 16));
                            fcvy it12 = fddqVarR3.iterator();
                            while (((fddp) it12).a) {
                                int iA16 = it12.a();
                                String strValueOf = String.valueOf(iA16);
                                e eVarA2 = mVarB2.a();
                                linkedHashMap.put(strValueOf, Float.valueOf((eVarA2 == null || (iD3 = eVarA2.d(6)) == 0) ? 0.0f : eVarA2.b.getFloat(eVarA2.e(iD3) + (iA16 * 4))));
                            }
                            dhwgVarA = dhyp.a(mVarB2, linkedHashMap);
                        } else {
                            dhwgVarA = null;
                        }
                    } else if (bA == 3 && (mVarB = jVarB2.b()) != null) {
                        e eVarA3 = mVarB.a();
                        fddq fddqVarR4 = fddu.r(0, (eVarA3 == null || (iD2 = eVarA3.d(4)) == 0) ? 0 : eVarA3.f(iD2));
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(fddqVarR4, 10)), 16));
                        fcvy it13 = fddqVarR4.iterator();
                        while (((fddp) it13).a) {
                            int iA17 = it13.a();
                            e eVarA4 = mVarB.a();
                            if (eVarA4 == null || (fVarA2 = eVarA4.a(iA17)) == null) {
                                strG = "";
                            } else {
                                int iD13 = fVarA2.d(4);
                                strG = iD13 != 0 ? fVarA2.g(iD13 + fVarA2.a) : null;
                                if (strG == null) {
                                }
                            }
                            e eVarA5 = mVarB.a();
                            linkedHashMap2.put(strG, Float.valueOf((eVarA5 == null || (fVarA = eVarA5.a(iA17)) == null || (iD = fVarA.d(6)) == 0) ? 0.0f : fVarA.b.getFloat(iD + fVarA.a)));
                        }
                        dhwgVarA = dhyp.a(mVarB, linkedHashMap2);
                    }
                }
                if (dhwgVarA != null) {
                    arrayList2.add(dhwgVarA);
                }
            }
        } else {
            arrayList2 = fcvo.a;
        }
        return new dhyq(dhvpVar, strG2, arrayList, arrayList2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }
}
