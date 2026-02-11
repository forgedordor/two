package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cfns implements cfmz {
    private final crqv a;
    private final fcsu b;
    private final cehg c;
    private final ajnn d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cfns(crqv crqvVar, cehg cehgVar, ajnn ajnnVar, fcsu fcsuVar) {
        this.a = crqvVar;
        this.c = cehgVar;
        this.d = ajnnVar;
        this.b = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cfmz
    public final /* synthetic */ eiju a(cfmy cfmyVar) {
        return cfmx.a(this, cfmyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00a7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0065 A[SYNTHETIC] */
    @Override // defpackage.cfmz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ eiju b(cfmy cfmyVar, evuh evuhVar) {
        epec epecVar = (epec) evuhVar;
        int i = ekgb.d;
        ekfw ekfwVar = new ekfw();
        if ((epecVar.b & 2) != 0) {
            ajnc ajncVar = new ajnc();
            epcy epcyVar = epecVar.e;
            if (epcyVar == null) {
                epcyVar = epcy.a;
            }
            if ((2 & epcyVar.b) != 0) {
                epcy epcyVar2 = epecVar.e;
                if (epcyVar2 == null) {
                    epcyVar2 = epcy.a;
                }
                ajncVar.b(epcyVar2.d ? ajnr.SEND : ajnr.DO_NOT_SEND);
            }
            epcy epcyVar3 = epecVar.e;
            if (((epcyVar3 == null ? epcy.a : epcyVar3).b & 4) != 0) {
                if (epcyVar3 == null) {
                    epcyVar3 = epcy.a;
                }
                ajncVar.c(epcyVar3.e ? ajns.SEND : ajns.DO_NOT_SEND);
            }
            ekfwVar.h(this.d.e(ajncVar.a()));
        } else {
            for (epew epewVar : epecVar.c) {
                if ((epewVar.b & 2) != 0) {
                    epep epepVar = epewVar.c;
                    if (epepVar == null) {
                        epepVar = epep.a;
                    }
                    epes epesVar = epepVar.c;
                    if (epesVar == null) {
                        epesVar = epes.a;
                    }
                    int iB = eper.b(epesVar.b);
                    if (iB == 0) {
                        iB = 1;
                    }
                    int i2 = -2;
                    int i3 = iB - 2;
                    if (i3 == 0) {
                        i2 = -1;
                        if (((dggw) this.b.b()).w(i2)) {
                            epev epevVar = epewVar.d;
                            if (epevVar == null) {
                                epevVar = epev.a;
                            }
                            ajnn ajnnVar = this.d;
                            ajnc ajncVar2 = new ajnc();
                            ajncVar2.a = Optional.of(epevVar.b ? ajnq.ENABLED : ajnq.DISABLED);
                            epcy epcyVar4 = epecVar.e;
                            if (epcyVar4 == null) {
                                epcyVar4 = epcy.a;
                            }
                            ajncVar2.b(epcyVar4.d ? ajnr.SEND : ajnr.DO_NOT_SEND);
                            epcy epcyVar5 = epecVar.e;
                            if (epcyVar5 == null) {
                                epcyVar5 = epcy.a;
                            }
                            ajncVar2.c(epcyVar5.e ? ajns.SEND : ajns.DO_NOT_SEND);
                            ekfwVar.h(ajnnVar.e(ajncVar2.a()));
                        }
                    } else {
                        if (i3 != 1) {
                            if (i3 == 2) {
                                i2 = epesVar.c;
                            }
                        }
                        if (((dggw) this.b.b()).w(i2)) {
                        }
                    }
                }
            }
        }
        if ((epecVar.b & 1) != 0) {
            eoxc eoxcVar = epecVar.d;
            if (eoxcVar == null) {
                eoxcVar = eoxc.a;
            }
            this.a.i("ditto_desktop_settings", eoxcVar.toByteArray());
        }
        eijz eijzVarA = eika.a(ekfwVar.g());
        final cehg cehgVar = this.c;
        cehgVar.getClass();
        return eiju.g(eijzVarA.b(new eooy() { // from class: cfnr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooy
            public final ListenableFuture a() {
                return cehgVar.c();
            }
        }, eoqg.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cfmz
    public final /* synthetic */ evuh c(evqs evqsVar) {
        return (epec) evsn.parseFrom(epec.a, evqsVar);
    }
}
