package defpackage;

import androidx.car.app.model.Alert;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import j$.util.Map;
import java.util.logging.Level;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class zpl implements fdpm {
    final /* synthetic */ zpw a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public zpl(zpw zpwVar) {
        this.a = zpwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: fO(Ljava/lang/Object;Lfcxy;)Ljava/lang/Object; */
    /* JADX DEBUG: Multi-variable search result rejected for r0v29, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r15v4, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r18v0, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r3v25, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r6v10, resolved type: E */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01c2, code lost:
    
        if (r5.f(r0, r2, r6, r3) != r4) goto L66;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x022d A[Catch: Exception -> 0x02f3, TryCatch #1 {Exception -> 0x02f3, blocks: (B:73:0x0227, B:75:0x022d, B:77:0x023b, B:78:0x024e, B:82:0x02d0, B:84:0x02d4, B:86:0x02e6, B:79:0x02af, B:81:0x02bd), top: B:95:0x0227 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02af A[Catch: Exception -> 0x02f3, TryCatch #1 {Exception -> 0x02f3, blocks: (B:73:0x0227, B:75:0x022d, B:77:0x023b, B:78:0x024e, B:82:0x02d0, B:84:0x02d4, B:86:0x02e6, B:79:0x02af, B:81:0x02bd), top: B:95:0x0227 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02d4 A[Catch: Exception -> 0x02f3, TryCatch #1 {Exception -> 0x02f3, blocks: (B:73:0x0227, B:75:0x022d, B:77:0x023b, B:78:0x024e, B:82:0x02d0, B:84:0x02d4, B:86:0x02e6, B:79:0x02af, B:81:0x02bd), top: B:95:0x0227 }] */
    @Override // defpackage.fdpm
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(fcti fctiVar, fcxy fcxyVar) throws Throwable {
        zpk zpkVar;
        fcsu fcsuVar;
        zph zphVar;
        int i;
        fcsu fcsuVar2;
        int iIntValue;
        ajlt ajltVar;
        ajlt ajltVar2;
        zpa zpaVar;
        MessageIdType messageIdType;
        if (fcxyVar instanceof zpk) {
            zpkVar = (zpk) fcxyVar;
            int i2 = zpkVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zpkVar.d = i2 - Integer.MIN_VALUE;
            } else {
                zpkVar = new zpk(this, fcxyVar);
            }
        }
        Object objA = zpkVar.b;
        fcyl fcylVar = fcyl.a;
        int i3 = zpkVar.d;
        try {
            if (i3 == 0) {
                fctl.b(objA);
                ekgb ekgbVar = (ekgb) fctiVar.a;
                ajlt ajltVar3 = (ajlt) fctiVar.b;
                if (ajltVar3 != null) {
                    zpw zpwVar = this.a;
                    fcsu fcsuVar3 = zpwVar.b;
                    zpy zpyVar = (zpy) fcsuVar3.b();
                    if (ekgbVar == null || ekgbVar.isEmpty()) {
                        fcsuVar = fcsuVar3;
                        zphVar = null;
                    } else {
                        zphVar = (zph) ekgbVar.get(0);
                        String str = zphVar.c;
                        ascy ascyVar = zpyVar.b;
                        int iA = ascyVar.a() ? ((zpe) zpyVar.a.b()).a(str) : ((Number) Map.EL.getOrDefault(zpe.a, str, Integer.valueOf(Alert.DURATION_SHOW_INDEFINITELY))).intValue();
                        int size = ekgbVar.size();
                        int i4 = 1;
                        while (i4 < size) {
                            ascy ascyVar2 = ascyVar;
                            String str2 = ((zph) ekgbVar.get(i4)).c;
                            if (ascyVar2.a()) {
                                i = size;
                                iIntValue = ((zpe) zpyVar.a.b()).a(str2);
                                fcsuVar2 = fcsuVar3;
                            } else {
                                i = size;
                                fcsuVar2 = fcsuVar3;
                                iIntValue = ((Number) Map.EL.getOrDefault(zpe.a, str2, Integer.valueOf(Alert.DURATION_SHOW_INDEFINITELY))).intValue();
                            }
                            if (iIntValue < iA) {
                                zphVar = (zph) ekgbVar.get(i4);
                                iA = iIntValue;
                            }
                            i4++;
                            ascyVar = ascyVar2;
                            size = i;
                            fcsuVar3 = fcsuVar2;
                        }
                        fcsuVar = fcsuVar3;
                    }
                    if (zphVar != null) {
                        awgn awgnVar = (awgn) zpwVar.f.b();
                        if (fdbq.f(awgnVar.f, zphVar.a)) {
                            awgnVar.e.g(awgn.b, null, null, dzua.SUCCESS);
                        }
                        zpy zpyVar2 = (zpy) fcsuVar.b();
                        zpkVar.a = ajltVar3;
                        zpkVar.d = 1;
                        objA = zpyVar2.a(zphVar, zpkVar);
                        ajltVar = ajltVar3;
                        if (objA != fcylVar) {
                        }
                        return fcylVar;
                    }
                }
                return fctx.a;
            }
            if (i3 != 1) {
                if (i3 == 2) {
                    fctl.b(objA);
                    ((ekrd) zpw.a.h().h("com/google/android/apps/messaging/conversation2/messagelist/screeneffects/ScreenEffectsUiAdapterImpl$listenAndPlayScreenEffect$1$2", "emit", 141, "ScreenEffectsUiAdapterImpl.kt")).q("Screen effect is discarded due to latency");
                    return fctx.a;
                }
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zpaVar = zpkVar.e;
                Object obj = zpkVar.a;
                fctl.b(objA);
                ajltVar2 = obj;
                try {
                    if (ykm.r(ajltVar2)) {
                        zqb zqbVar = (zqb) this.a.e.b();
                        if (zpaVar.d != null) {
                            ((ains) zqbVar.a.b()).e("Bugle.MessageScreenEffects.Received.Count", zqa.a(r3) - 1);
                        }
                    } else {
                        zpw zpwVar2 = this.a;
                        zqb zqbVar2 = (zqb) zpwVar2.e.b();
                        if (zpaVar.d != null) {
                            ((ains) zqbVar2.a.b()).e("Bugle.MessageScreenEffects.Sent.Count", zqa.a(r4) - 1);
                        }
                        ailn ailnVarA = ((zqc) zpwVar2.g.b()).a.a();
                        ellg ellgVar = (ellg) ellh.a.createBuilder();
                        ellgVar.getClass();
                        elgr.g(ellf.SCREEN_EFFECTS_EVENT, ellgVar);
                        enhl enhlVar = (enhl) enhm.a.createBuilder();
                        enhlVar.getClass();
                        enhlVar.copyOnWrite();
                        enhm enhmVar = (enhm) enhlVar.instance;
                        enhmVar.b |= 1;
                        enhmVar.c = true;
                        evsn evsnVarBuild = enhlVar.build();
                        evsnVarBuild.getClass();
                        ellgVar.copyOnWrite();
                        ellh ellhVar = (ellh) ellgVar.instance;
                        ellhVar.ct = (enhm) evsnVarBuild;
                        ellhVar.h |= 1073741824;
                        ailnVarA.j((ellg) elgr.a(ellgVar).toBuilder(), aioj.LOG_SPEC_SCREEN_EFFECTS_EVENT);
                    }
                    messageIdType = zpaVar.b;
                    if (messageIdType != null) {
                        awgn awgnVar2 = (awgn) this.a.f.b();
                        if (fdbq.f(awgnVar2.f, messageIdType)) {
                            awgnVar2.e.g(awgn.c, null, null, dzua.SUCCESS);
                            awgnVar2.f = null;
                        }
                    }
                } catch (Exception e) {
                    ((ekrd) zpw.a.a(Level.WARNING).g(e).h("com/google/android/apps/messaging/conversation2/messagelist/screeneffects/ScreenEffectsUiAdapterImpl$listenAndPlayScreenEffect$1$2", "emit", 186, "ScreenEffectsUiAdapterImpl.kt")).q("Could not log the screen effect feature usage or latency");
                }
                return fctx.a;
            }
            Object obj2 = zpkVar.a;
            fctl.b(objA);
            ajltVar = obj2;
            zpa zpaVar2 = (zpa) objA;
            String str3 = zpaVar2.a;
            if (str3 != null) {
                if (ykm.r(ajltVar)) {
                    if (this.a.h.f().toEpochMilli() - ajltVar.p().toEpochMilli() > ((Number) crbf.bq.e()).floatValue()) {
                        zpw zpwVar3 = this.a;
                        zqb zqbVar3 = (zqb) zpwVar3.e.b();
                        if (zpaVar2.d != null) {
                            ((ains) zqbVar3.a.b()).e("Bugle.MessageScreenEffects.AbandonedSent.Count", zqa.a(r6) - 1);
                        }
                        MessageIdType messageIdType2 = zpaVar2.b;
                        if (messageIdType2 != null) {
                            awgn awgnVar3 = (awgn) zpwVar3.f.b();
                            if (fdbq.f(awgnVar3.f, messageIdType2)) {
                                awgnVar3.e.g(awgn.d, null, null, dzua.SUCCESS);
                                awgnVar3.f = null;
                            }
                        }
                        crif crifVar = (crif) zpwVar3.d.b();
                        ConversationIdType conversationIdTypeA = ajwb.a(zpwVar3.c.d());
                        String str4 = zpaVar2.a;
                        ezaj ezajVar = ezaj.CONSUMED;
                        zpkVar.a = null;
                        zpkVar.d = 2;
                    } else {
                        zpw zpwVar4 = this.a;
                        zpwVar4.k.a(new xuy(zpaVar2.c));
                        crif crifVar2 = (crif) zpwVar4.d.b();
                        ConversationIdType conversationIdTypeA2 = ajwb.a(zpwVar4.c.d());
                        ezaj ezajVar2 = ezaj.CONSUMED;
                        zpkVar.a = ajltVar;
                        zpkVar.e = zpaVar2;
                        zpkVar.d = 3;
                        if (crifVar2.f(conversationIdTypeA2, str3, ezajVar2, zpkVar) != fcylVar) {
                            ajltVar2 = ajltVar;
                            zpaVar = zpaVar2;
                            if (ykm.r(ajltVar2)) {
                            }
                            messageIdType = zpaVar.b;
                            if (messageIdType != null) {
                            }
                        }
                    }
                    return fcylVar;
                }
            }
            return fctx.a;
        } catch (Exception e2) {
            ((ekrd) zpw.a.a(Level.WARNING).g(e2).h("com/google/android/apps/messaging/conversation2/messagelist/screeneffects/ScreenEffectsUiAdapterImpl$listenAndPlayScreenEffect$1$2", "emit", 148, "ScreenEffectsUiAdapterImpl.kt")).q("Could not determine if the screen effect's latency is over threshold");
            return fctx.a;
        }
    }
}
