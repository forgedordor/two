package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Map;
import j$.util.concurrent.ConcurrentHashMap;
import j$.util.concurrent.ConcurrentMap;
import j$.util.function.Function$CC;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cfrw implements cfrl {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/net/inboxmessagedispatcher/InboxMessageDispatcherImpl");
    public final cepf b;
    public final cedp c;
    public final Map d;
    public final ains e;
    public final cub f;
    public final eosc g;
    public final cenj h;
    public final cogw i;
    private final Map j;
    private final fcsu k;
    private final fdjx l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cfrw(Map map, Map map2, cenj cenjVar, eosd eosdVar, fdjx fdjxVar, cogw cogwVar, ains ainsVar, fcsu fcsuVar, cepf cepfVar, cedp cedpVar) {
        new AtomicReference();
        this.f = new cub(100);
        this.b = cepfVar;
        this.c = cedpVar;
        this.d = map;
        this.j = map2;
        this.h = cenjVar;
        this.g = eosdVar;
        this.l = fdjxVar;
        this.i = cogwVar;
        this.e = ainsVar;
        this.k = fcsuVar;
        for (ezji ezjiVar : map.keySet()) {
            ekrw ekrwVarG = a.g();
            ekrwVarG.X(eksq.a, "BugleNetwork");
            ((ekrd) ((ekrd) ekrwVarG).h("com/google/android/apps/messaging/shared/net/inboxmessagedispatcher/InboxMessageDispatcherImpl", "<init>", 116, "InboxMessageDispatcherImpl.java")).r("InboxMessageDispatcherImpl: Registered InboxMessageHandler type: %d", ezjiVar.a());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cfrl
    public final eiju a(final ezjj ezjjVar) {
        fdkf fdkfVarA;
        eieu eieuVarK = eiiy.k("InboxMessageDispatcherImpl::handleInboxMessage");
        try {
            awhc awhcVar = (awhc) this.k.b();
            Map map = this.j;
            ezji ezjiVarB = ezji.b(ezjjVar.d);
            if (ezjiVarB == null) {
                ezjiVarB = ezji.UNRECOGNIZED;
            }
            String strA = ((awgo) Map.EL.getOrDefault(map, ezjiVarB, new awgo() { // from class: cfrm
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.awgo
                public final String a(Object obj) {
                    return "default key for parallel execution";
                }
            })).a(ezjjVar);
            fdjx fdjxVar = this.l;
            awhb awhbVar = new awhb(new eooy() { // from class: cfrn
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX WARN: Removed duplicated region for block: B:34:0x0107  */
                @Override // defpackage.eooy
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final ListenableFuture a() {
                    Boolean boolValueOf;
                    final ezjj ezjjVar2 = ezjjVar;
                    final String str = ezjjVar2.c;
                    ezji ezjiVarB2 = ezji.b(ezjjVar2.d);
                    if (ezjiVarB2 == null) {
                        ezjiVarB2 = ezji.UNRECOGNIZED;
                    }
                    final cfrw cfrwVar = this.a;
                    final fcsu fcsuVar = (fcsu) cfrwVar.d.get(ezjiVarB2);
                    if (fcsuVar == null) {
                        ekrw ekrwVarJ = cfrw.a.j();
                        ekrwVarJ.X(eksq.a, "BugleNetwork");
                        ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/net/inboxmessagedispatcher/InboxMessageDispatcherImpl", "handleInboxMessageWithinSpanInternal", 175, "InboxMessageDispatcherImpl.java")).w("InboxMessageDispatcherImpl: Got InboxMessage without handler type: %d message ID: %s", ezjjVar2.d, str);
                        cfrwVar.e.e("Bugle.Net.InboxMessageDispatcher.HandleInboxMessage.NoHandler.Count", ezjjVar2.d);
                        ezol ezolVar = ezjjVar2.i;
                        if (ezolVar == null) {
                            ezolVar = ezol.a;
                        }
                        ezjh ezjhVarB = ezjh.b(ezjjVar2.k);
                        if (ezjhVarB == null) {
                            ezjhVarB = ezjh.UNRECOGNIZED;
                        }
                        return cfrwVar.c(str, ezolVar, ezjhVarB).h(new ejvr() { // from class: cfrs
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.ejvr
                            public final Object apply(Object obj) {
                                return false;
                            }
                        }, eoqg.a);
                    }
                    long epochMilli = cfrwVar.i.f().toEpochMilli();
                    cub cubVar = cfrwVar.f;
                    synchronized (cubVar) {
                        Long l = (Long) cubVar.c(str);
                        if (l != null && epochMilli < l.longValue() + 45000) {
                            ekrw ekrwVarE = cfrw.a.e();
                            ekrwVarE.X(eksq.a, "BugleNetwork");
                            ((ekrd) ((ekrd) ekrwVarE).h("com/google/android/apps/messaging/shared/net/inboxmessagedispatcher/InboxMessageDispatcherImpl", "handleInboxMessageWithinSpanInternal", 192, "InboxMessageDispatcherImpl.java")).I("InboxMessageDispatcherImpl: Skipping message messageId: %s cachedAt: %d current: %d", str, l, Long.valueOf(epochMilli));
                            return eijx.e(false);
                        }
                        Long lValueOf = Long.valueOf(epochMilli);
                        cubVar.d(str, lValueOf);
                        ekrw ekrwVarE2 = cfrw.a.e();
                        ekrwVarE2.X(eksq.a, "BugleNetwork");
                        ((ekrd) ((ekrd) ekrwVarE2).h("com/google/android/apps/messaging/shared/net/inboxmessagedispatcher/InboxMessageDispatcherImpl", "handleInboxMessageWithinSpanInternal", 199, "InboxMessageDispatcherImpl.java")).I("InboxMessageDispatcherImpl: Handling message and added timestamp to cache type: %d messageId: %s timestamp: %d", Integer.valueOf(ezjjVar2.d), str, lValueOf);
                        eiju eijuVarE = eijx.e(null);
                        if (aprx.a()) {
                            ezji ezjiVarB3 = ezji.b(ezjjVar2.d);
                            if (ezjiVarB3 == null) {
                                ezjiVarB3 = ezji.UNRECOGNIZED;
                            }
                            if (ezjiVarB3 == ezji.CMS_RPC_MESSAGE) {
                                boolValueOf = true;
                            }
                        } else {
                            ezji ezjiVarB4 = ezji.b(ezjjVar2.d);
                            if (ezjiVarB4 == null) {
                                ezjiVarB4 = ezji.UNRECOGNIZED;
                            }
                            if (ezjiVarB4 == ezji.DITTO) {
                                try {
                                    epby epbyVarB = epby.b(((eoxe) evsn.parseFrom(eoxe.a, ezjjVar2.e, evrr.a())).c);
                                    if (epbyVarB == null) {
                                        epbyVarB = epby.UNRECOGNIZED;
                                    }
                                    boolValueOf = Boolean.valueOf(epbyVarB.equals(epby.CREATE_GAIA_PAIRING_CLIENT_FINISHED));
                                } catch (evtj e) {
                                    ekrw ekrwVarJ2 = cfrw.a.j();
                                    ekrwVarJ2.X(eksq.a, "BugleNetwork");
                                    ((ekrd) ((ekrd) ((ekrd) ekrwVarJ2).g(e)).h("com/google/android/apps/messaging/shared/net/inboxmessagedispatcher/InboxMessageDispatcherImpl", "shouldAckBeforeHandling", (char) 264, "InboxMessageDispatcherImpl.java")).q("Failed to parse request");
                                    boolValueOf = false;
                                }
                            } else {
                                boolValueOf = false;
                            }
                        }
                        final boolean zBooleanValue = boolValueOf.booleanValue();
                        if (zBooleanValue) {
                            ekrw ekrwVarH = cfrw.a.h();
                            ekrwVarH.X(eksq.a, "BugleNetwork");
                            ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/net/inboxmessagedispatcher/InboxMessageDispatcherImpl", "handleInboxMessageWithinSpanInternal", 207, "InboxMessageDispatcherImpl.java")).t("InboxMessageDispatcherImpl: message(%s) should ack before being handled", str);
                            ezol ezolVar2 = ezjjVar2.i;
                            if (ezolVar2 == null) {
                                ezolVar2 = ezol.a;
                            }
                            ezjh ezjhVarB2 = ezjh.b(ezjjVar2.k);
                            if (ezjhVarB2 == null) {
                                ezjhVarB2 = ezjh.UNRECOGNIZED;
                            }
                            eijuVarE = cfrwVar.c(str, ezolVar2, ezjhVarB2);
                        }
                        return eijuVarE.i(new eooz() { // from class: cfrt
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.eooz
                            public final ListenableFuture a(Object obj) {
                                cfoy cfoyVar = (cfoy) fcsuVar.b();
                                final ezjj ezjjVar3 = ezjjVar2;
                                eiju eijuVarA = cfoyVar.a(ezjjVar3);
                                final boolean z = zBooleanValue;
                                ejvr ejvrVar = new ejvr() { // from class: cfrq
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejvr
                                    public final Object apply(Object obj2) {
                                        boolean z2 = false;
                                        if (((Boolean) obj2).booleanValue() && !z) {
                                            z2 = true;
                                        }
                                        return Boolean.valueOf(z2);
                                    }
                                };
                                final cfrw cfrwVar2 = cfrwVar;
                                eiju eijuVarH = eijuVarA.h(ejvrVar, cfrwVar2.g);
                                final String str2 = str;
                                return eijuVarH.e(Throwable.class, new ejvr() { // from class: cfrr
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejvr
                                    public final Object apply(Object obj2) {
                                        ekrw ekrwVarJ3 = cfrw.a.j();
                                        ekrwVarJ3.X(eksq.a, "BugleNetwork");
                                        ((ekrd) ((ekrd) ((ekrd) ekrwVarJ3).g((Throwable) obj2)).h("com/google/android/apps/messaging/shared/net/inboxmessagedispatcher/InboxMessageDispatcherImpl", "handleInboxMessageWithinSpanInternal", 228, "InboxMessageDispatcherImpl.java")).t("InboxMessageDispatcherImpl: Failed to handle message messageId: %s", str2);
                                        cfrwVar2.e.e("Bugle.Net.InboxMessageDispatcher.HandleInboxMessage.HandlerFailed.Count", ezjjVar3.d);
                                        return false;
                                    }
                                }, eoqg.a);
                            }
                        }, cfrwVar.g);
                    }
                }
            }, null);
            if (fdbq.f(strA, "default key for parallel execution")) {
                fcyi fcyiVar = fcyi.a;
                fdkfVarA = fdin.b(fdjxVar, eicg.a(fcyiVar), fdjz.a, new awha(awhbVar, null));
            } else {
                ConcurrentHashMap concurrentHashMap = awhcVar.a;
                final fdap fdapVar = new fdap() { // from class: awgy
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj) {
                        ((String) obj).getClass();
                        return new eizx();
                    }
                };
                eizx eizxVar = (eizx) ConcurrentMap.EL.computeIfAbsent(concurrentHashMap, strA, new Function() { // from class: awgz
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return fdapVar.invoke(obj);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                eizxVar.getClass();
                fdkfVarA = ejaa.a(fdjxVar, eizxVar, awhbVar);
            }
            eiju eijuVarI = auvw.a(fdkfVarA).i(new eooz() { // from class: cfro
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eooz
                public final ListenableFuture a(Object obj) {
                    ezjj ezjjVar2 = ezjjVar;
                    Boolean bool = (Boolean) obj;
                    String str = ezjjVar2.c;
                    ekrw ekrwVarH = cfrw.a.h();
                    ekrwVarH.X(eksq.a, "BugleNetwork");
                    ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/net/inboxmessagedispatcher/InboxMessageDispatcherImpl", "handleInboxMessageWithinSpan", 156, "InboxMessageDispatcherImpl.java")).D("InboxMessageDispatcherImpl: Handled message messageId: %s shouldAck: %s", str, bool);
                    if (!bool.booleanValue()) {
                        return eijx.e(null);
                    }
                    ezol ezolVar = ezjjVar2.i;
                    if (ezolVar == null) {
                        ezolVar = ezol.a;
                    }
                    ezjh ezjhVarB = ezjh.b(ezjjVar2.k);
                    if (ezjhVarB == null) {
                        ezjhVarB = ezjh.UNRECOGNIZED;
                    }
                    return this.a.c(str, ezolVar, ezjhVarB);
                }
            }, this.g);
            eieuVarK.b(eijuVarI);
            eieuVarK.close();
            return eijuVarI;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cfrl
    public final boolean b(ekfn ekfnVar) {
        LinkedHashMap linkedHashMap;
        cub cubVar = this.f;
        synchronized (cubVar) {
            synchronized (cubVar.b) {
                cwg cwgVar = cubVar.a;
                linkedHashMap = new LinkedHashMap(cwgVar.c().size());
                for (Map.Entry entry : cwgVar.c()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
        }
        return linkedHashMap.keySet().containsAll(ekfnVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju c(final String str, final ezol ezolVar, final ezjh ezjhVar) {
        return this.c.l().i(new eooz() { // from class: cfrp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                ezns eznsVar = (ezns) obj;
                if (ezjh.EPHEMERAL.equals(ezjhVar)) {
                    return eijx.e(null);
                }
                ezol ezolVar2 = ezolVar;
                final String str2 = str;
                cfrw cfrwVar = this.a;
                ezpg ezpgVar = (ezpg) ezph.a.createBuilder();
                ezpgVar.copyOnWrite();
                ezph ezphVar = (ezph) ezpgVar.instance;
                str2.getClass();
                ezphVar.c = str2;
                ezpgVar.copyOnWrite();
                ezph ezphVar2 = (ezph) ezpgVar.instance;
                ezolVar2.getClass();
                ezphVar2.d = ezolVar2;
                ezphVar2.b |= 1;
                ezph ezphVar3 = (ezph) ezpgVar.build();
                ekrw ekrwVarG = cfrw.a.g();
                ekrwVarG.X(eksq.a, "BugleNetwork");
                ((ekrd) ((ekrd) ekrwVarG).h("com/google/android/apps/messaging/shared/net/inboxmessagedispatcher/InboxMessageDispatcherImpl", "ackRequest", 315, "InboxMessageDispatcherImpl.java")).t("InboxMessageDispatcherImpl: acking message messageId: %s", str2);
                String strK = cfrwVar.c.k();
                ezhn ezhnVar = (ezhn) ezho.a.createBuilder();
                ezhnVar.a(ezphVar3);
                ezpo ezpoVarA = cfrwVar.h.a(strK);
                evqs evqsVar = eznsVar.b;
                ezpoVarA.copyOnWrite();
                ezpp ezppVar = (ezpp) ezpoVarA.instance;
                ezpp ezppVar2 = ezpp.a;
                evqsVar.getClass();
                ezppVar.f = evqsVar;
                ezhnVar.copyOnWrite();
                ezho ezhoVar = (ezho) ezhnVar.instance;
                ezpp ezppVar3 = (ezpp) ezpoVarA.build();
                ezppVar3.getClass();
                ezhoVar.c = ezppVar3;
                ezhoVar.b |= 1;
                return cfrwVar.b.a((ezho) ezhnVar.build()).h(new ejvr() { // from class: cfrv
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj2) {
                        ekrw ekrwVarH = cfrw.a.h();
                        ekrwVarH.X(eksq.a, "BugleNetwork");
                        ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/net/inboxmessagedispatcher/InboxMessageDispatcherImpl", "ackRequest", 328, "InboxMessageDispatcherImpl.java")).t("InboxMessageDispatcherImpl: Acked message messageId: %s", str2);
                        return null;
                    }
                }, eoqg.a);
            }
        }, this.g).e(Throwable.class, new ejvr() { // from class: cfru
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                ekrw ekrwVarJ = cfrw.a.j();
                ekrwVarJ.X(eksq.a, "BugleNetwork");
                ((ekrd) ((ekrd) ((ekrd) ekrwVarJ).g((Throwable) obj)).h("com/google/android/apps/messaging/shared/net/inboxmessagedispatcher/InboxMessageDispatcherImpl", "ackRequestCatchingThrowable", 285, "InboxMessageDispatcherImpl.java")).D("InboxMessageDispatcherImpl: Failed to ack message messageId: %s messageClass: %s", str, ezjhVar);
                return null;
            }
        }, eoqg.a);
    }
}
