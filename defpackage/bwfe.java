package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bwfe implements cmpi {
    public final bwem a;
    public final bwdn b;
    public final cmnp c;
    private final bwdz d;
    private final cmsq e;
    private final eosc f;
    private final bwmz g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bwfe(eosc eoscVar, bwem bwemVar, bwdn bwdnVar, bwdz bwdzVar, cmsq cmsqVar, cmnp cmnpVar, bwmz bwmzVar) {
        this.a = bwemVar;
        this.b = bwdnVar;
        this.d = bwdzVar;
        this.e = cmsqVar;
        this.c = cmnpVar;
        this.f = eoscVar;
        this.g = bwmzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00e7 A[Catch: all -> 0x0130, TryCatch #0 {all -> 0x0130, blocks: (B:3:0x0006, B:5:0x000c, B:7:0x0057, B:9:0x005f, B:11:0x0065, B:13:0x0077, B:17:0x00e1, B:19:0x00e7, B:22:0x0129, B:20:0x00ff, B:14:0x00d1, B:15:0x00d9, B:21:0x0122), top: B:32:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00ff A[Catch: all -> 0x0130, TryCatch #0 {all -> 0x0130, blocks: (B:3:0x0006, B:5:0x000c, B:7:0x0057, B:9:0x005f, B:11:0x0065, B:13:0x0077, B:17:0x00e1, B:19:0x00e7, B:22:0x0129, B:20:0x00ff, B:14:0x00d1, B:15:0x00d9, B:21:0x0122), top: B:32:0x0006 }] */
    @Override // defpackage.cmpi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final eiju a(final MessageCoreData messageCoreData, asrg asrgVar, Optional optional) {
        eiju eijuVarA;
        final asrg asrgVar2;
        eieu eieuVarK = eiiy.k("EtouffeeRcsChatMessageSender#sendChatMessage");
        try {
            if (messageCoreData.cB()) {
                aufs aufsVar = (aufs) aufx.a.createBuilder();
                aufw aufwVar = aufw.USER;
                aufsVar.copyOnWrite();
                aufx aufxVar = (aufx) aufsVar.instance;
                aufxVar.c = aufwVar.d;
                aufxVar.b |= 1;
                aufu aufuVar = aufu.HIGH;
                aufsVar.copyOnWrite();
                aufx aufxVar2 = (aufx) aufsVar.instance;
                aufxVar2.d = aufuVar.e;
                aufxVar2.b |= 2;
                aufsVar.copyOnWrite();
                aufx aufxVar3 = (aufx) aufsVar.instance;
                aufxVar3.b |= 4;
                aufxVar3.e = false;
                final aufx aufxVar4 = (aufx) aufsVar.build();
                if (bwbv.d()) {
                    bwmz bwmzVar = this.g;
                    if (bwmzVar.c(messageCoreData)) {
                        if (bwmzVar.c(messageCoreData)) {
                            Optional optionalA = civb.a(messageCoreData.ac(), civa.ETOUFFEE_NAMESPACE, "recipient");
                            if (optionalA.isPresent()) {
                                cqbd cqbdVarA = bwmz.a.a();
                                cqbdVarA.I("Switch to 1:1 channel for the message retry.");
                                cqbdVarA.h(messageCoreData.F());
                                cqbdVarA.r();
                                aubn aubnVar = (aubn) aubq.a.createBuilder();
                                aubp aubpVar = aubp.PHONE;
                                aubnVar.copyOnWrite();
                                aubq aubqVar = (aubq) aubnVar.instance;
                                aubqVar.c = aubpVar.f;
                                aubqVar.b |= 1;
                                Object obj = optionalA.get();
                                aubnVar.copyOnWrite();
                                aubq aubqVar2 = (aubq) aubnVar.instance;
                                aubqVar2.b |= 2;
                                aubqVar2.d = (String) obj;
                                aubq aubqVar3 = (aubq) aubnVar.build();
                                asrgVar2 = new asrg(aubqVar3);
                                if (messageCoreData.cY()) {
                                }
                            } else {
                                bwmz.a.p("Remote user Id is not available.");
                            }
                        } else {
                            bwmz.a.m("The message is not a retry message.");
                        }
                        asrgVar2 = asrgVar;
                        if (messageCoreData.cY()) {
                        }
                    } else {
                        asrgVar2 = asrgVar;
                        if (messageCoreData.cY()) {
                            eijuVarA = this.c.f(messageCoreData, asrgVar2, this.d, new bwfb(), (aucl) optional.orElse(null), aufxVar4);
                        } else {
                            eiju eijuVarO = this.c.o(messageCoreData, asrgVar2, this.a, new bwfb(), aufxVar4);
                            eooz eoozVar = new eooz() { // from class: bwfc
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.eooz
                                public final ListenableFuture a(Object obj2) {
                                    chvf chvfVar = (chvf) obj2;
                                    if (chvfVar.c() != 0) {
                                        return eijx.e(chvfVar);
                                    }
                                    aufx aufxVar5 = aufxVar4;
                                    asrg asrgVar3 = asrgVar2;
                                    MessageCoreData messageCoreData2 = messageCoreData;
                                    bwfe bwfeVar = this.a;
                                    return bwfeVar.c.g(messageCoreData2, asrgVar3, bwfeVar.b, new bwfb(), aufxVar5);
                                }
                            };
                            eosc eoscVar = this.f;
                            eijuVarA = eijuVarO.i(eoozVar, eoscVar).h(new ejvr() { // from class: bwfd
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejvr
                                public final Object apply(Object obj2) {
                                    chvf chvfVar = (chvf) obj2;
                                    if (chvfVar.c() != 0) {
                                        return chvfVar;
                                    }
                                    MessageCoreData messageCoreData2 = messageCoreData;
                                    bwfe bwfeVar = this.a;
                                    if (cmnp.p(messageCoreData2) || cmnp.j(messageCoreData2, bwfeVar.b)) {
                                        return chvfVar;
                                    }
                                    chve chveVarJ = chvf.j(3, 10003);
                                    chveVarJ.b(1);
                                    enxt enxtVar = (enxt) enxu.a.createBuilder();
                                    enxv enxvVar = (enxv) enxw.a.createBuilder();
                                    enxvVar.copyOnWrite();
                                    enxw enxwVar = (enxw) enxvVar.instance;
                                    enxwVar.e = 1;
                                    enxwVar.b |= 4;
                                    enxi enxiVar = enxi.CHAT_API_EMPTY_CHAT_MESSAGE;
                                    enxvVar.copyOnWrite();
                                    enxw enxwVar2 = (enxw) enxvVar.instance;
                                    enxwVar2.f = enxiVar.D;
                                    enxwVar2.b |= 8;
                                    enxtVar.copyOnWrite();
                                    enxu enxuVar = (enxu) enxtVar.instance;
                                    enxw enxwVar3 = (enxw) enxvVar.build();
                                    enxwVar3.getClass();
                                    enxuVar.c = enxwVar3;
                                    enxuVar.b = 1 | enxuVar.b;
                                    ((chue) chveVarJ).d = (enxu) enxtVar.build();
                                    return chveVarJ.a();
                                }
                            }, eoscVar);
                        }
                    }
                }
            } else {
                eijuVarA = this.e.a(messageCoreData, asrgVar, optional);
            }
            eieuVarK.b(eijuVarA);
            eieuVarK.close();
            return eijuVarA;
        } finally {
        }
    }
}
