package defpackage;

import android.os.Bundle;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.rcs.client.messaging.data.AutoValue_MessageReceipt;
import com.google.android.rcs.client.messaging.data.MessageReceipt;
import j$.util.Optional;
import java.util.concurrent.Callable;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bwpc implements cbud {
    private final bwip a;
    private final atzt b;
    private final fcyh c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bwpc(bwip bwipVar, atzt atztVar, fcyh fcyhVar) {
        fcyhVar.getClass();
        this.a = bwipVar;
        this.b = atztVar;
        this.c = fcyhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cbud
    public final Object a(atys atysVar, MessageReceipt messageReceipt, fcxy fcxyVar) {
        return eicj.a(this.c, new bwoz(this, atysVar, messageReceipt, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(atys atysVar, MessageReceipt messageReceipt, fcxy fcxyVar) throws Throwable {
        bwpa bwpaVar;
        eiju eijuVarH;
        eiju eijuVarE;
        int i;
        Object obj;
        MessageReceipt messageReceipt2;
        atys atysVar2 = atysVar;
        if (fcxyVar instanceof bwpa) {
            bwpaVar = (bwpa) fcxyVar;
            int i2 = bwpaVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bwpaVar.c = i2 - Integer.MIN_VALUE;
            } else {
                bwpaVar = new bwpa(this, fcxyVar);
            }
        }
        Object obj2 = bwpaVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = bwpaVar.c;
        if (i3 == 0) {
            fctl.b(obj2);
            final bwip bwipVar = this.a;
            AutoValue_MessageReceipt autoValue_MessageReceipt = (AutoValue_MessageReceipt) messageReceipt;
            efkk efkkVar = autoValue_MessageReceipt.a;
            efkk efkkVar2 = efkk.DELIVERY;
            boolean zEquals = efkkVar.equals(efkkVar2);
            boolean zEquals2 = efkkVar.equals(efkk.DISPLAY);
            if (zEquals || zEquals2) {
                Optional optional = autoValue_MessageReceipt.d;
                if (!optional.isEmpty()) {
                    cqce cqceVar = bwip.a;
                    cqbd cqbdVarC = cqceVar.c();
                    cqbdVarC.I("Processing IMDN with encrypted data extension");
                    atuy atuyVar = (atuy) atysVar2;
                    aufh aufhVar = atuyVar.a;
                    cqbdVarC.h(basd.a(aufhVar.j));
                    cqbdVarC.B("isDelivery", zEquals);
                    cqbdVarC.B("isDisplay", zEquals2);
                    cqbdVarC.r();
                    if (efkkVar.equals(efkkVar2)) {
                        bwipVar.i.e("Bugle.Etouffee.DeliveryImdn.ChatApi.Format", bwbx.a(3));
                    }
                    if (bwbv.g() && bwip.i(aufhVar) && zEquals) {
                        try {
                            final eyfr eyfrVar = (eyfr) evsn.parseFrom(eyfr.a, (evqs) optional.get(), evrr.a());
                            if (eyfrVar.e) {
                                cqceVar.m("The message is a group FTD IMDN.");
                                bwipVar.i.e("Bugle.Etouffee.DeliveryImdn.ChatApi.Format", bwbx.a(4));
                                final basd basdVarA = basd.a(bwjh.a(eyfrVar.c).getMessageId());
                                cqbd cqbdVarC2 = cqceVar.c();
                                cqbdVarC2.I("Handling FTD.");
                                cqbdVarC2.h(basdVarA);
                                cqbdVarC2.r();
                                aubq aubqVar = aufhVar.h;
                                if (aubqVar == null) {
                                    aubqVar = aubq.a;
                                }
                                if ((aufhVar.c & 64) != 0) {
                                    String str = aubqVar.d;
                                    int length = str.length();
                                    int iCharCount = 0;
                                    while (iCharCount < length) {
                                        int iCodePointAt = str.codePointAt(iCharCount);
                                        if (Character.isWhitespace(iCodePointAt)) {
                                            iCharCount += Character.charCount(iCodePointAt);
                                        } else {
                                            aubq aubqVar2 = aufhVar.d;
                                            if (aubqVar2 == null) {
                                                aubqVar2 = aubq.a;
                                            }
                                            final aubq aubqVar3 = aubqVar2;
                                            final aubq aubqVar4 = aubqVar;
                                            eijuVarE = eijx.g(new Callable() { // from class: bwhu
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.concurrent.Callable
                                                public final Object call() {
                                                    bwiq bwiqVar = bwipVar.g;
                                                    eyfr eyfrVar2 = eyfrVar;
                                                    basd basdVar = basdVarA;
                                                    if (bwiqVar.a(eyfrVar2, basdVar, aubqVar3, aubqVar4)) {
                                                        cqbd cqbdVarC3 = bwip.a.c();
                                                        cqbdVarC3.I("FTD handling was scheduled.");
                                                        cqbdVarC3.h(basdVar);
                                                        cqbdVarC3.r();
                                                        return atav.SUCCESS;
                                                    }
                                                    cqbd cqbdVarE = bwip.a.e();
                                                    cqbdVarE.I("Failed to schedule FTD handling.");
                                                    cqbdVarE.h(basdVar);
                                                    cqbdVarE.r();
                                                    return atav.FAIL_NO_RETRY;
                                                }
                                            }, bwipVar.j);
                                            eijuVarH = eijuVarE.h(new bwim(), bwipVar.k);
                                        }
                                    }
                                    cqceVar.n("Local identity is absent in incoming chat message request.");
                                    eijuVarE = eijx.e(atav.FAIL_NO_RETRY);
                                    eijuVarH = eijuVarE.h(new bwim(), bwipVar.k);
                                } else {
                                    cqceVar.n("Local identity is absent in incoming chat message request.");
                                    eijuVarE = eijx.e(atav.FAIL_NO_RETRY);
                                    eijuVarH = eijuVarE.h(new bwim(), bwipVar.k);
                                }
                            } else {
                                eijuVarH = bwipVar.c(atysVar2, (evqs) optional.get()).h(new bwim(), bwipVar.k);
                            }
                        } catch (evtj e) {
                            cqbd cqbdVarE = bwip.a.e();
                            cqbdVarE.I("Unable to parse the incoming chat message content as a MessageEnvelope.");
                            cqbdVarE.A("errorMessage", e.getMessage());
                            cqbdVarE.r();
                            bwipVar.n.c(basd.a(atuyVar.a.j), 18);
                            bwipVar.i.e("Bugle.Etouffee.DecryptionAborted.Reason", bwbw.INVALID_PROTOCOL_BUFFER.y);
                            eijuVarH = eijx.e(bwar.a(atav.FAIL_NO_RETRY));
                        }
                    } else {
                        eijuVarH = bwipVar.c(atysVar2, (evqs) optional.get()).h(new bwim(), bwipVar.k);
                    }
                }
                final basd basdVarA2 = basd.a(autoValue_MessageReceipt.b);
                final basd basdVarA3 = basd.a(((atuy) atysVar2).a.j);
                eijuVarH = (basd.l(basdVarA2) ? eijx.g(new Callable() { // from class: bwib
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        MessageCoreData messageCoreDataY = ((baxe) bwipVar.o.b()).y(basdVarA2);
                        if (messageCoreDataY != null) {
                            return Boolean.valueOf(messageCoreDataY.cB());
                        }
                        return false;
                    }
                }, bwipVar.j) : eijx.e(false)).h(new ejvr() { // from class: bwht
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj3) {
                        if (((Boolean) obj3).booleanValue()) {
                            basd basdVar = basdVarA3;
                            basd basdVar2 = basdVarA2;
                            bwip bwipVar2 = bwipVar;
                            cqbd cqbdVarC3 = bwip.a.c();
                            cqbdVarC3.I("Message receipt does not contain the encrypted-data extension.");
                            cqbdVarC3.I("Original message");
                            cqbdVarC3.h(basdVar2);
                            cqbdVarC3.I("Imdn message");
                            cqbdVarC3.h(basdVar);
                            cqbdVarC3.r();
                            bwey bweyVar = bwipVar2.n;
                            if (bweyVar.c.a()) {
                                ((cbqh) bweyVar.b.b()).c(basdVar, basdVar2, 4, 24, 43);
                            } else {
                                bweyVar.f(basdVar, basdVar2, 4, 24, 43);
                            }
                        }
                        return bwap.a;
                    }
                }, bwipVar.k);
            } else {
                bwip.a.p("Incoming message is not a delivery or display receipt, skipping.");
                eijuVarH = eijx.e(bwap.a);
            }
            eijuVarH.getClass();
            bwpaVar.d = (atuy) atysVar2;
            bwpaVar.e = autoValue_MessageReceipt;
            i = 1;
            bwpaVar.c = 1;
            Object objC = fdxs.c(eijuVarH, bwpaVar);
            if (objC != fcylVar) {
                obj = objC;
                messageReceipt2 = messageReceipt;
            }
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
            return obj2;
        }
        AutoValue_MessageReceipt autoValue_MessageReceipt2 = bwpaVar.e;
        atuy atuyVar2 = bwpaVar.d;
        fctl.b(obj2);
        obj = obj2;
        messageReceipt2 = autoValue_MessageReceipt2;
        atysVar2 = atuyVar2;
        i = 1;
        bwjy bwjyVar = (bwjy) obj;
        if (bwjyVar.b() == i) {
            return bwjyVar.a();
        }
        bwpaVar.d = null;
        bwpaVar.e = null;
        bwpaVar.c = 2;
        fdiu fdiuVar = new fdiu(fcym.c(bwpaVar), i);
        fdiuVar.B();
        this.b.a(atysVar2, new bwpb(fdiuVar), Bundle.EMPTY).g(messageReceipt2);
        Object objM = fdiuVar.m();
        return objM == fcylVar ? fcylVar : objM;
    }
}
