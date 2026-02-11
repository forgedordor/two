package defpackage;

import android.os.Bundle;
import androidx.car.app.model.Alert;
import com.google.android.apps.messaging.label.data.classification.SuperSortLabel;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import j$.util.Collection;
import j$.util.DesugarArrays;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import j$.util.stream.Collectors;
import j$.util.stream.Stream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.Callable;
import java.util.function.Consumer;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class aarv implements aari {
    static final cczv a = cdag.e(cdag.b, "donation_recent_collector_max_message_count", 50);
    static final cczv b = cdag.e(cdag.b, "donation_recent_collector_max_conversation_count", Alert.DURATION_SHOW_INDEFINITELY);
    static final cczv c = cdag.e(cdag.b, "donation_recent_collector_max_messages_per_conversation", 10);
    static final cczv d = cdag.h(cdag.b, "donation_recent_collector_include_sent_messages", false);
    static final cczv e = cdag.h(cdag.b, "donation_recent_collector_include_long_code_messages", true);
    static final cczv f = cdag.h(cdag.b, "donation_recent_collector_include_group_conversations", false);
    static final cczi g = cdag.c(cdag.b, "donation_recent_collector_edit_distance_threshold", 0.0d);
    public static final /* synthetic */ int k = 0;
    public final fcsu h;
    public final fcsu i;
    public final fcsu j;
    private final eosc l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aarv(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, eosc eoscVar) {
        this.h = fcsuVar;
        this.i = fcsuVar2;
        this.j = fcsuVar3;
        this.l = eoscVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aari
    public final eiju a(final Bundle bundle) {
        return eijx.g(new Callable() { // from class: aart
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:68:0x019c A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:75:0x0141 A[SYNTHETIC] */
            @Override // java.util.concurrent.Callable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object call() {
                HashSet hashSet;
                aarg aargVarA;
                aaqu aaquVar = new aaqu();
                aaquVar.c(((Boolean) aarv.e.e()).booleanValue());
                aaquVar.b();
                aaquVar.d(((Boolean) aarv.d.e()).booleanValue());
                aaquVar.e(((Double) aarv.g.e()).doubleValue());
                aaquVar.f(aasj.a());
                aaquVar.a = bundle;
                aarb aarbVarG = aaquVar.g();
                String[] strArr = MessagesTable.a;
                brec brecVar = new brec();
                brecVar.A(false);
                aaqv aaqvVar = (aaqv) aarbVarG;
                if (!aaqvVar.b) {
                    brecVar.ae(100);
                }
                bqhc bqhcVarA = bqhf.a();
                bqhcVarA.A("getUnprocessedMessages");
                bqgm bqgmVar = bqhf.c.b;
                bqhcVarA.c(bqgmVar);
                bqhcVarA.d(new Function() { // from class: aars
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        bqhe bqheVar = (bqhe) obj;
                        int i = aarv.k;
                        bqheVar.ap(new dqty("message_labels.label", 2, Integer.valueOf(SuperSortLabel.PERSONAL.i)));
                        return bqheVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                bqhcVarA.D((String) DesugarArrays.stream(new bqgz[]{new bqgz(bqgmVar)}).map(new Function() { // from class: bqhb
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return ((bqgz) obj).a();
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }).collect(Collectors.joining(", ")));
                int iIntValue = ((Integer) aarv.a.e()).intValue();
                bqhcVarA.y(iIntValue + iIntValue);
                bqgn bqgnVar = (bqgn) bqhcVarA.b().q(bqgmVar);
                try {
                    ekgb ekgbVarC = bqgnVar.c();
                    aarv aarvVar = this.a;
                    bqgnVar.close();
                    brecVar.t(ekgbVarC);
                    baxe baxeVar = (baxe) aarvVar.h.b();
                    brdv brdvVar = new brdv(brecVar);
                    cczv cczvVar = aarv.a;
                    int iIntValue2 = ((Integer) cczvVar.e()).intValue();
                    ekgb<MessageCoreData> ekgbVarI = baxeVar.I(brdvVar, iIntValue2 + iIntValue2);
                    final HashMap map = new HashMap();
                    HashMap map2 = new HashMap();
                    cczv cczvVar2 = aarv.f;
                    if (((Boolean) cczvVar2.e()).booleanValue()) {
                        hashSet = null;
                    } else {
                        Stream map3 = Collection.EL.stream(ekgbVarI).map(new Function() { // from class: aarp
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                return ((MessageCoreData) obj).A();
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        });
                        int i = ekgb.d;
                        final ekgb ekgbVar = (ekgb) map3.collect(ekcv.a);
                        botb botbVarE = botm.e();
                        botbVarE.A("+getOneOnOneConversationsIfGroupsExcluded");
                        botbVarE.c(botm.c.a);
                        botbVarE.i(new Function() { // from class: aarq
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                botl botlVar = (botl) obj;
                                int i2 = aarv.k;
                                botlVar.u(ekgbVar);
                                botlVar.j(0);
                                botlVar.A();
                                return botlVar;
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        });
                        hashSet = new HashSet(botbVarE.b().g());
                    }
                    int i2 = 0;
                    for (MessageCoreData messageCoreData : ekgbVarI) {
                        ConversationIdType conversationIdTypeA = messageCoreData.A();
                        if (hashSet == null || hashSet.contains(conversationIdTypeA)) {
                            if (map.containsKey(conversationIdTypeA)) {
                                ArrayList arrayList = (ArrayList) map.get(conversationIdTypeA);
                                arrayList.getClass();
                                if (arrayList.size() != ((Integer) aarv.c.e()).intValue()) {
                                    aargVarA = ((aard) aarvVar.i.b()).a(aarbVarG, messageCoreData, map2);
                                    if (aargVarA != null) {
                                        if (!map.containsKey(conversationIdTypeA)) {
                                            map.put(conversationIdTypeA, new ArrayList());
                                        }
                                        ArrayList arrayList2 = (ArrayList) map.get(conversationIdTypeA);
                                        arrayList2.getClass();
                                        arrayList2.add(aargVarA);
                                        i2++;
                                        if (i2 == ((Integer) cczvVar.e()).intValue()) {
                                            break;
                                        }
                                    } else {
                                        continue;
                                    }
                                } else {
                                    continue;
                                }
                            } else if (map.size() == ((Integer) aarv.b.e()).intValue()) {
                                continue;
                            } else {
                                aargVarA = ((aard) aarvVar.i.b()).a(aarbVarG, messageCoreData, map2);
                                if (aargVarA != null) {
                                }
                            }
                        }
                    }
                    int i3 = ekgb.d;
                    ekfw ekfwVar = new ekfw();
                    for (ConversationIdType conversationIdType : map.keySet()) {
                        ArrayList arrayList3 = (ArrayList) map.get(conversationIdType);
                        String strD = ((aarg) arrayList3.get(0)).d();
                        int size = arrayList3.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 < size) {
                                aarg aargVar = (aarg) arrayList3.get(i4);
                                if (!((Boolean) cczvVar2.e()).booleanValue() && aargVar.e() && !aargVar.d().equals(strD)) {
                                    ekfwVar.h(conversationIdType);
                                    auvh.h(((cden) aarvVar.j.b()).a(new IllegalStateException("Found 1:1 conversation with multiple destinations".concat(String.valueOf(cqcv.a(conversationIdType))))));
                                    break;
                                }
                                if (!aaqvVar.b && !aargVar.e()) {
                                    ekfwVar.h(conversationIdType);
                                    auvh.h(((cden) aarvVar.j.b()).a(new IllegalStateException("Found non-incoming message".concat(String.valueOf(cqcv.a(conversationIdType))))));
                                    break;
                                }
                                i4++;
                            }
                        }
                    }
                    Collection.EL.stream(ekfwVar.g()).forEach(new Consumer() { // from class: aaru
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Consumer
                        /* renamed from: accept */
                        public final void z(Object obj) {
                            map.remove((ConversationIdType) obj);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                    return (ekgb) Collection.EL.stream(map.keySet()).map(new Function() { // from class: aarr
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            int i5 = aarv.k;
                            aaqw aaqwVar = new aaqw();
                            aaqwVar.b((Iterable) map.get((ConversationIdType) obj));
                            return aaqwVar.c();
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }).collect(ekcv.a);
                } catch (Throwable th) {
                    try {
                        bqgnVar.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        }, this.l);
    }
}
