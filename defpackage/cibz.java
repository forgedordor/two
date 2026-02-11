package defpackage;

import android.net.Uri;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import com.google.android.ims.rcsservice.group.GroupInfo;
import com.google.android.ims.rcsservice.group.UserInfo;
import j$.util.Collection;
import j$.util.Comparator;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.ToLongFunction;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cibz implements cicm {
    private static final cqce c = cqce.g("BugleDataModel", "DefaultRcsConversationAndThreadIdGetterImpl");
    private static final ekrg d = ekrg.c("com/google/android/apps/messaging/shared/rcs/conversation/DefaultRcsConversationAndThreadIdGetterImpl");
    public final fcsu a;
    public final aqnw b;
    private final eosc e;
    private final cicl f;
    private final ciux g;
    private final ains h;
    private final fcsu i;
    private final fcsu j;
    private final fcsu k;
    private final fcsu l;
    private final cidd m;
    private final eygg n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cibz(eosc eoscVar, cicl ciclVar, ciux ciuxVar, ains ainsVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, cidd ciddVar, eygg eyggVar, aqnw aqnwVar) {
        this.e = eoscVar;
        this.f = ciclVar;
        this.g = ciuxVar;
        this.h = ainsVar;
        this.i = fcsuVar;
        this.j = fcsuVar2;
        this.k = fcsuVar3;
        this.a = fcsuVar4;
        this.l = fcsuVar5;
        this.m = ciddVar;
        this.n = eyggVar;
        this.b = aqnwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static ekgb e(botl botlVar) {
        botb botbVarE = botm.e();
        botbVarE.A("+queryConversationsTableWithIdAndThreadIdProjection");
        botbVarE.f(new Function() { // from class: ciba
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                bopp boppVar = (bopp) obj;
                return new bopq[]{boppVar.a, boppVar.b};
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        botbVarE.h(botlVar);
        return botbVarE.b().z();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static ekgb f(cibv cibvVar, Optional optional) {
        ciad ciadVar = (ciad) cibvVar;
        ekgb ekgbVar = ciadVar.a;
        if (ekgbVar.size() == 1) {
            cqbd cqbdVarA = c.a();
            cqbdVarA.I("Single conversation matched by all parameters query.");
            cqbdVarA.r();
            optional.ifPresent(new Consumer() { // from class: ciak
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    emac emacVar = (emac) obj;
                    emacVar.copyOnWrite();
                    emag emagVar = (emag) emacVar.instance;
                    emag emagVar2 = emag.a;
                    emagVar.b |= 256;
                    emagVar.k = 1;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            optional.ifPresent(new Consumer() { // from class: cibm
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    emac emacVar = (emac) obj;
                    emacVar.copyOnWrite();
                    emag emagVar = (emag) emacVar.instance;
                    emag emagVar2 = emag.a;
                    emagVar.h = 1;
                    emagVar.b |= 32;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            return ekgbVar;
        }
        Optional optional2 = ciadVar.b;
        if (optional2.isPresent() && ((ekgb) optional2.get()).size() == 1) {
            cqbd cqbdVarA2 = c.a();
            cqbdVarA2.I("Single conversation matched by global identifiers fallback query.");
            cqbdVarA2.r();
            optional.ifPresent(new Consumer() { // from class: cibn
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    emac emacVar = (emac) obj;
                    emacVar.copyOnWrite();
                    emag emagVar = (emag) emacVar.instance;
                    emag emagVar2 = emag.a;
                    emagVar.b |= 256;
                    emagVar.k = 1;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            optional.ifPresent(new Consumer() { // from class: cibo
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    emac emacVar = (emac) obj;
                    emacVar.copyOnWrite();
                    emag emagVar = (emag) emacVar.instance;
                    emag emagVar2 = emag.a;
                    emagVar.h = 2;
                    emagVar.b |= 32;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            return (ekgb) optional2.get();
        }
        Optional optional3 = ciadVar.c;
        if (optional3.isPresent() && ((ekgb) optional3.get()).size() == 1) {
            cqbd cqbdVarA3 = c.a();
            cqbdVarA3.I("Single conversation matched by session ID fallback query.");
            cqbdVarA3.r();
            optional.ifPresent(new Consumer() { // from class: cibp
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    emac emacVar = (emac) obj;
                    emacVar.copyOnWrite();
                    emag emagVar = (emag) emacVar.instance;
                    emag emagVar2 = emag.a;
                    emagVar.b |= 256;
                    emagVar.k = 1;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            optional.ifPresent(new Consumer() { // from class: cibq
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    emac emacVar = (emac) obj;
                    emacVar.copyOnWrite();
                    emag emagVar = (emag) emacVar.instance;
                    emag emagVar2 = emag.a;
                    emagVar.h = 3;
                    emagVar.b |= 32;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            return (ekgb) optional3.get();
        }
        Optional optional4 = ciadVar.d;
        if (optional4.isPresent()) {
            final int size = ((ekgb) optional4.get()).size();
            cqbd cqbdVarA4 = c.a();
            cqbdVarA4.y("NumberOfConversationsMatched", size);
            cqbdVarA4.I("Multiple conversations matched by Telephony fallback query.");
            cqbdVarA4.r();
            optional.ifPresent(new Consumer() { // from class: cial
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    emac emacVar = (emac) obj;
                    emacVar.copyOnWrite();
                    emag emagVar = (emag) emacVar.instance;
                    emag emagVar2 = emag.a;
                    emagVar.b |= 256;
                    emagVar.k = size;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            optional.ifPresent(new Consumer() { // from class: ciam
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    emac emacVar = (emac) obj;
                    emacVar.copyOnWrite();
                    emag emagVar = (emag) emacVar.instance;
                    emag emagVar2 = emag.a;
                    emagVar.h = 5;
                    emagVar.b |= 32;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            return (ekgb) optional4.get();
        }
        if (optional2.isPresent() && !((ekgb) optional2.get()).isEmpty()) {
            final int size2 = ((ekgb) optional2.get()).size();
            cqbd cqbdVarA5 = c.a();
            cqbdVarA5.y("NumberOfConversationsMatched", size2);
            cqbdVarA5.I("Multiple conversations matched by global identifiers fallback query.");
            cqbdVarA5.r();
            optional.ifPresent(new Consumer() { // from class: cian
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    emac emacVar = (emac) obj;
                    emacVar.copyOnWrite();
                    emag emagVar = (emag) emacVar.instance;
                    emag emagVar2 = emag.a;
                    emagVar.b |= 256;
                    emagVar.k = size2;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            optional.ifPresent(new Consumer() { // from class: ciao
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    emac emacVar = (emac) obj;
                    emacVar.copyOnWrite();
                    emag emagVar = (emag) emacVar.instance;
                    emag emagVar2 = emag.a;
                    emagVar.h = 2;
                    emagVar.b |= 32;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            return (ekgb) optional2.get();
        }
        if (optional3.isPresent() && !((ekgb) optional3.get()).isEmpty()) {
            final int size3 = ((ekgb) optional3.get()).size();
            cqbd cqbdVarA6 = c.a();
            cqbdVarA6.y("NumberOfConversationsMatched", size3);
            cqbdVarA6.I("Multiple conversations matched by session ID fallback query.");
            cqbdVarA6.r();
            optional.ifPresent(new Consumer() { // from class: ciav
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    emac emacVar = (emac) obj;
                    emacVar.copyOnWrite();
                    emag emagVar = (emag) emacVar.instance;
                    emag emagVar2 = emag.a;
                    emagVar.b |= 256;
                    emagVar.k = size3;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            optional.ifPresent(new Consumer() { // from class: cibg
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    emac emacVar = (emac) obj;
                    emacVar.copyOnWrite();
                    emag emagVar = (emag) emacVar.instance;
                    emag emagVar2 = emag.a;
                    emagVar.h = 3;
                    emagVar.b |= 32;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            return (ekgb) optional3.get();
        }
        final int size4 = ekgbVar.size();
        cqbd cqbdVarA7 = c.a();
        cqbdVarA7.y("NumberOfConversationsMatched", size4);
        cqbdVarA7.I("Multiple conversations matched by all parameters query.");
        cqbdVarA7.r();
        optional.ifPresent(new Consumer() { // from class: cibk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                emac emacVar = (emac) obj;
                emacVar.copyOnWrite();
                emag emagVar = (emag) emacVar.instance;
                emag emagVar2 = emag.a;
                emagVar.b |= 256;
                emagVar.k = size4;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        if (size4 > 0) {
            optional.ifPresent(new Consumer() { // from class: cibl
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    emac emacVar = (emac) obj;
                    emacVar.copyOnWrite();
                    emag emagVar = (emag) emacVar.instance;
                    emag emagVar2 = emag.a;
                    emagVar.h = 1;
                    emagVar.b |= 32;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
        }
        return ekgbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void g(final boolean z, boolean z2, Optional optional) {
        if (optional.isEmpty()) {
            return;
        }
        Object obj = optional.get();
        ((evsf) obj).copyOnWrite();
        emag emagVar = (emag) ((emac) obj).instance;
        emag emagVar2 = emag.a;
        emagVar.b |= 128;
        emagVar.j = z2;
        final cidd ciddVar = this.m;
        final emag emagVar3 = (emag) ((evsf) optional.get()).build();
        ((eksl) cidd.a.n().h("com/google/android/apps/messaging/shared/rcs/conversation/analytics/RcsGroupResolutionAnalytics", "logRcsGroupResolution", 45, "RcsGroupResolutionAnalytics.java")).q("Sending GroupResolution event to Clearcut");
        ciddVar.b.k(new Supplier() { // from class: cidc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Supplier
            public final Object get() {
                ellv ellvVar = (ellv) elmc.b.createBuilder();
                ellvVar.copyOnWrite();
                elmc elmcVar = (elmc) ellvVar.instance;
                elmcVar.d = 10;
                elmcVar.c |= 1;
                ellvVar.copyOnWrite();
                elmc elmcVar2 = (elmc) ellvVar.instance;
                elmcVar2.e = (true != z ? 3 : 2) - 1;
                elmcVar2.c |= 2;
                cidd ciddVar2 = ciddVar;
                elpy elpyVarA = ciddVar2.d.a(ciddVar2.c.a(chvn.r));
                ellvVar.copyOnWrite();
                elmc elmcVar3 = (elmc) ellvVar.instance;
                elmcVar3.g = elpyVarA;
                elmcVar3.c |= 8;
                enwr enwrVarA = ((chzn) ciddVar2.e.b()).a();
                ellvVar.copyOnWrite();
                elmc elmcVar4 = (elmc) ellvVar.instance;
                elmcVar4.h = enwrVarA.N;
                elmcVar4.c |= 16;
                ellvVar.copyOnWrite();
                elmc elmcVar5 = (elmc) ellvVar.instance;
                emag emagVar4 = emagVar3;
                emagVar4.getClass();
                elmcVar5.l = emagVar4;
                elmcVar5.c |= 1024;
                return (elmc) ellvVar.build();
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cicm
    public final ConversationIdType a(cicr cicrVar) throws Throwable {
        cpeb cpebVarC = c(cicrVar);
        return cpebVarC == null ? barn.a : cpebVarC.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final cnqj b(ConversationIdType conversationIdType) {
        if (((Boolean) avos.d.e()).booleanValue()) {
            return ((avmr) this.l.b()).a(conversationIdType);
        }
        bojh bojhVarB = botm.b(conversationIdType);
        return bojhVarB != null ? bojhVarB.N() : new cnqj();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:298:0x051a */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:311:0x02b5 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:312:0x02b5 */
    /* JADX DEBUG: Type inference failed for r0v18. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r14v17. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r14v19. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r2v12. Raw type applied. Possible types: E */
    /* JADX DEBUG: Type inference failed for r3v68. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r3v8. Raw type applied. Possible types: E */
    /* JADX DEBUG: Type inference failed for r4v14. Raw type applied. Possible types: E */
    /* JADX DEBUG: Type inference failed for r4v51. Raw type applied. Possible types: E */
    /* JADX WARN: Can't wrap try/catch for region: R(11:22|(2:302|23)|(9:25|(0)(1:28)|295|30|(1:32)(1:33)|34|(22:36|(20:42|(1:44)|46|(1:79)(9:50|288|51|(1:53)(5:(1:55)(1:56)|57|(3:60|(4:305|68|312|311)(4:310|67|313|311)|58)|306|69)|70|(2:73|71)|304|74|75)|80|(2:82|(1:84))(2:85|(3:87|(1:89)|(1:91))(2:92|(1:94)))|95|(2:97|(1:99))|100|(1:102)|103|(1:105)|106|107|298|(1:109)(6:111|112|(2:114|(1:116))(1:117)|(1:119)(2:120|(1:122))|123|124)|110|(0)(0)|123|124)|45|46|(1:48)|79|80|(0)(0)|95|(0)|100|(0)|103|(0)|106|107|298|(0)(0)|110|(0)(0)|123|124)(4:127|292|128|129)|136|137)|29|295|30|(0)(0)|34|(0)(0)|136|137) */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x067c, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x067d, code lost:
    
        r3 = "Bugle.Rcs.Groups.Conversation.Resolution.Latency";
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x04c1 A[Catch: all -> 0x067c, TryCatch #4 {all -> 0x067c, blocks: (B:30:0x0146, B:34:0x0160, B:36:0x0194, B:38:0x01b6, B:40:0x01bc, B:42:0x01c2, B:44:0x0206, B:46:0x0249, B:48:0x024f, B:50:0x0262, B:75:0x03b7, B:80:0x0406, B:82:0x0415, B:84:0x0423, B:95:0x047b, B:97:0x0486, B:99:0x04a7, B:100:0x04b6, B:102:0x04c1, B:103:0x04c8, B:105:0x04f7, B:106:0x0505, B:109:0x051c, B:111:0x0544, B:85:0x042b, B:87:0x0432, B:89:0x0455, B:91:0x045e, B:92:0x0466, B:94:0x0474, B:77:0x03f4, B:78:0x03ff, B:33:0x0152, B:51:0x026f, B:53:0x028f, B:70:0x035f, B:71:0x0367, B:73:0x036d, B:74:0x03af, B:55:0x029d, B:57:0x02ad, B:58:0x02b5, B:60:0x02bb, B:62:0x02ee, B:65:0x02fb, B:67:0x0306, B:69:0x0357), top: B:295:0x0146, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x04f7 A[Catch: all -> 0x067c, TryCatch #4 {all -> 0x067c, blocks: (B:30:0x0146, B:34:0x0160, B:36:0x0194, B:38:0x01b6, B:40:0x01bc, B:42:0x01c2, B:44:0x0206, B:46:0x0249, B:48:0x024f, B:50:0x0262, B:75:0x03b7, B:80:0x0406, B:82:0x0415, B:84:0x0423, B:95:0x047b, B:97:0x0486, B:99:0x04a7, B:100:0x04b6, B:102:0x04c1, B:103:0x04c8, B:105:0x04f7, B:106:0x0505, B:109:0x051c, B:111:0x0544, B:85:0x042b, B:87:0x0432, B:89:0x0455, B:91:0x045e, B:92:0x0466, B:94:0x0474, B:77:0x03f4, B:78:0x03ff, B:33:0x0152, B:51:0x026f, B:53:0x028f, B:70:0x035f, B:71:0x0367, B:73:0x036d, B:74:0x03af, B:55:0x029d, B:57:0x02ad, B:58:0x02b5, B:60:0x02bb, B:62:0x02ee, B:65:0x02fb, B:67:0x0306, B:69:0x0357), top: B:295:0x0146, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x051c A[Catch: all -> 0x067c, TRY_ENTER, TryCatch #4 {all -> 0x067c, blocks: (B:30:0x0146, B:34:0x0160, B:36:0x0194, B:38:0x01b6, B:40:0x01bc, B:42:0x01c2, B:44:0x0206, B:46:0x0249, B:48:0x024f, B:50:0x0262, B:75:0x03b7, B:80:0x0406, B:82:0x0415, B:84:0x0423, B:95:0x047b, B:97:0x0486, B:99:0x04a7, B:100:0x04b6, B:102:0x04c1, B:103:0x04c8, B:105:0x04f7, B:106:0x0505, B:109:0x051c, B:111:0x0544, B:85:0x042b, B:87:0x0432, B:89:0x0455, B:91:0x045e, B:92:0x0466, B:94:0x0474, B:77:0x03f4, B:78:0x03ff, B:33:0x0152, B:51:0x026f, B:53:0x028f, B:70:0x035f, B:71:0x0367, B:73:0x036d, B:74:0x03af, B:55:0x029d, B:57:0x02ad, B:58:0x02b5, B:60:0x02bb, B:62:0x02ee, B:65:0x02fb, B:67:0x0306, B:69:0x0357), top: B:295:0x0146, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0544 A[Catch: all -> 0x067c, TRY_LEAVE, TryCatch #4 {all -> 0x067c, blocks: (B:30:0x0146, B:34:0x0160, B:36:0x0194, B:38:0x01b6, B:40:0x01bc, B:42:0x01c2, B:44:0x0206, B:46:0x0249, B:48:0x024f, B:50:0x0262, B:75:0x03b7, B:80:0x0406, B:82:0x0415, B:84:0x0423, B:95:0x047b, B:97:0x0486, B:99:0x04a7, B:100:0x04b6, B:102:0x04c1, B:103:0x04c8, B:105:0x04f7, B:106:0x0505, B:109:0x051c, B:111:0x0544, B:85:0x042b, B:87:0x0432, B:89:0x0455, B:91:0x045e, B:92:0x0466, B:94:0x0474, B:77:0x03f4, B:78:0x03ff, B:33:0x0152, B:51:0x026f, B:53:0x028f, B:70:0x035f, B:71:0x0367, B:73:0x036d, B:74:0x03af, B:55:0x029d, B:57:0x02ad, B:58:0x02b5, B:60:0x02bb, B:62:0x02ee, B:65:0x02fb, B:67:0x0306, B:69:0x0357), top: B:295:0x0146, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x05c3  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x05c5 A[Catch: all -> 0x066d, TryCatch #6 {all -> 0x066d, blocks: (B:120:0x05c5, B:122:0x05ff, B:114:0x054d, B:116:0x058a, B:117:0x05b0), top: B:298:0x051a }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0671  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0064 A[Catch: all -> 0x0bfc, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x0bfc, blocks: (B:3:0x0010, B:20:0x009f, B:22:0x00a8, B:6:0x0039, B:9:0x0041, B:16:0x0064), top: B:296:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0152 A[Catch: all -> 0x067c, TryCatch #4 {all -> 0x067c, blocks: (B:30:0x0146, B:34:0x0160, B:36:0x0194, B:38:0x01b6, B:40:0x01bc, B:42:0x01c2, B:44:0x0206, B:46:0x0249, B:48:0x024f, B:50:0x0262, B:75:0x03b7, B:80:0x0406, B:82:0x0415, B:84:0x0423, B:95:0x047b, B:97:0x0486, B:99:0x04a7, B:100:0x04b6, B:102:0x04c1, B:103:0x04c8, B:105:0x04f7, B:106:0x0505, B:109:0x051c, B:111:0x0544, B:85:0x042b, B:87:0x0432, B:89:0x0455, B:91:0x045e, B:92:0x0466, B:94:0x0474, B:77:0x03f4, B:78:0x03ff, B:33:0x0152, B:51:0x026f, B:53:0x028f, B:70:0x035f, B:71:0x0367, B:73:0x036d, B:74:0x03af, B:55:0x029d, B:57:0x02ad, B:58:0x02b5, B:60:0x02bb, B:62:0x02ee, B:65:0x02fb, B:67:0x0306, B:69:0x0357), top: B:295:0x0146, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0194 A[Catch: all -> 0x067c, TryCatch #4 {all -> 0x067c, blocks: (B:30:0x0146, B:34:0x0160, B:36:0x0194, B:38:0x01b6, B:40:0x01bc, B:42:0x01c2, B:44:0x0206, B:46:0x0249, B:48:0x024f, B:50:0x0262, B:75:0x03b7, B:80:0x0406, B:82:0x0415, B:84:0x0423, B:95:0x047b, B:97:0x0486, B:99:0x04a7, B:100:0x04b6, B:102:0x04c1, B:103:0x04c8, B:105:0x04f7, B:106:0x0505, B:109:0x051c, B:111:0x0544, B:85:0x042b, B:87:0x0432, B:89:0x0455, B:91:0x045e, B:92:0x0466, B:94:0x0474, B:77:0x03f4, B:78:0x03ff, B:33:0x0152, B:51:0x026f, B:53:0x028f, B:70:0x035f, B:71:0x0367, B:73:0x036d, B:74:0x03af, B:55:0x029d, B:57:0x02ad, B:58:0x02b5, B:60:0x02bb, B:62:0x02ee, B:65:0x02fb, B:67:0x0306, B:69:0x0357), top: B:295:0x0146, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:5:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0415 A[Catch: all -> 0x067c, TryCatch #4 {all -> 0x067c, blocks: (B:30:0x0146, B:34:0x0160, B:36:0x0194, B:38:0x01b6, B:40:0x01bc, B:42:0x01c2, B:44:0x0206, B:46:0x0249, B:48:0x024f, B:50:0x0262, B:75:0x03b7, B:80:0x0406, B:82:0x0415, B:84:0x0423, B:95:0x047b, B:97:0x0486, B:99:0x04a7, B:100:0x04b6, B:102:0x04c1, B:103:0x04c8, B:105:0x04f7, B:106:0x0505, B:109:0x051c, B:111:0x0544, B:85:0x042b, B:87:0x0432, B:89:0x0455, B:91:0x045e, B:92:0x0466, B:94:0x0474, B:77:0x03f4, B:78:0x03ff, B:33:0x0152, B:51:0x026f, B:53:0x028f, B:70:0x035f, B:71:0x0367, B:73:0x036d, B:74:0x03af, B:55:0x029d, B:57:0x02ad, B:58:0x02b5, B:60:0x02bb, B:62:0x02ee, B:65:0x02fb, B:67:0x0306, B:69:0x0357), top: B:295:0x0146, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x042b A[Catch: all -> 0x067c, TryCatch #4 {all -> 0x067c, blocks: (B:30:0x0146, B:34:0x0160, B:36:0x0194, B:38:0x01b6, B:40:0x01bc, B:42:0x01c2, B:44:0x0206, B:46:0x0249, B:48:0x024f, B:50:0x0262, B:75:0x03b7, B:80:0x0406, B:82:0x0415, B:84:0x0423, B:95:0x047b, B:97:0x0486, B:99:0x04a7, B:100:0x04b6, B:102:0x04c1, B:103:0x04c8, B:105:0x04f7, B:106:0x0505, B:109:0x051c, B:111:0x0544, B:85:0x042b, B:87:0x0432, B:89:0x0455, B:91:0x045e, B:92:0x0466, B:94:0x0474, B:77:0x03f4, B:78:0x03ff, B:33:0x0152, B:51:0x026f, B:53:0x028f, B:70:0x035f, B:71:0x0367, B:73:0x036d, B:74:0x03af, B:55:0x029d, B:57:0x02ad, B:58:0x02b5, B:60:0x02bb, B:62:0x02ee, B:65:0x02fb, B:67:0x0306, B:69:0x0357), top: B:295:0x0146, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0486 A[Catch: all -> 0x067c, TryCatch #4 {all -> 0x067c, blocks: (B:30:0x0146, B:34:0x0160, B:36:0x0194, B:38:0x01b6, B:40:0x01bc, B:42:0x01c2, B:44:0x0206, B:46:0x0249, B:48:0x024f, B:50:0x0262, B:75:0x03b7, B:80:0x0406, B:82:0x0415, B:84:0x0423, B:95:0x047b, B:97:0x0486, B:99:0x04a7, B:100:0x04b6, B:102:0x04c1, B:103:0x04c8, B:105:0x04f7, B:106:0x0505, B:109:0x051c, B:111:0x0544, B:85:0x042b, B:87:0x0432, B:89:0x0455, B:91:0x045e, B:92:0x0466, B:94:0x0474, B:77:0x03f4, B:78:0x03ff, B:33:0x0152, B:51:0x026f, B:53:0x028f, B:70:0x035f, B:71:0x0367, B:73:0x036d, B:74:0x03af, B:55:0x029d, B:57:0x02ad, B:58:0x02b5, B:60:0x02bb, B:62:0x02ee, B:65:0x02fb, B:67:0x0306, B:69:0x0357), top: B:295:0x0146, inners: #0 }] */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r25v10 */
    /* JADX WARN: Type inference failed for: r25v15, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r25v16 */
    /* JADX WARN: Type inference failed for: r25v17 */
    /* JADX WARN: Type inference failed for: r25v18 */
    /* JADX WARN: Type inference failed for: r25v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r25v8 */
    /* JADX WARN: Type inference failed for: r25v9, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v26, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v53, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v12, types: [java.lang.Object, java.util.List] */
    @Override // defpackage.cicm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final cpeb c(final cicr cicrVar) throws Throwable {
        eieu eieuVar;
        Throwable th;
        awgi awgiVar;
        ekgb ekgbVar;
        boolean z;
        String str;
        eieu eieuVar2;
        boolean z2;
        ekgb ekgbVar2;
        Optional optional;
        awgi awgiVar2;
        cpeb cpebVarD;
        cpeb cpebVarD2;
        cnqj cnqjVarB;
        final cnqj cnqjVarF;
        boolean zC;
        boolean z3;
        cicj cicjVarA;
        boolean z4;
        String str2;
        fcsu fcsuVar;
        Optional optionalX;
        Optional optionalEmpty;
        ekgb ekgbVarE;
        ekgb ekgbVar3;
        Optional optional2;
        Optional optional3;
        cibv cibvVarA;
        ekgb ekgbVar4;
        Optional optional4;
        ekgb ekgbVarF;
        Optional map;
        String str3;
        final cpeb cpebVarC;
        String str4;
        ?? r25;
        ekgp ekgpVarC;
        eieu eieuVarK = eiiy.k("getConversationIdAndThreadId");
        try {
            Optional optionalEmpty2 = Optional.empty();
            fcsu fcsuVar2 = this.k;
            awgi awgiVar3 = (awgi) fcsuVar2.b();
            int i = ekgb.d;
            ekgb ekgbVar5 = ekoe.a;
            Optional optionalEmpty3 = Optional.empty();
            boolean z5 = true;
            if (!((Boolean) avos.a.e()).booleanValue() && !((ciaj) cicrVar).c) {
                if (!((Boolean) avow.d.e()).booleanValue()) {
                    try {
                        if (((Boolean) avow.e.e()).booleanValue()) {
                            Optional optional5 = ((ciaj) cicrVar).l;
                            if (optional5.get().size() > 0) {
                                String strB = ejwk.b(((ParticipantsTable.BindData) optional5.get().get(0)).T());
                                awgi awgiVar4 = (awgi) fcsuVar2.b();
                                ekgb ekgbVarR = ekgb.r(strB);
                                optionalEmpty3 = ((avpc) this.j.b()).q(strB);
                                awgiVar = awgiVar4;
                                ekgbVar = ekgbVarR;
                                z = true;
                            } else {
                                awgiVar = awgiVar3;
                                ekgbVar = ekgbVar5;
                                z = false;
                            }
                            try {
                                if (((ciaj) cicrVar).c) {
                                    Optional optional6 = ((ciaj) cicrVar).n;
                                    ejwl.b(optional6.isPresent(), "RcsGroupResolutionTriggerSource must be set for RCS group queries.");
                                    final emac emacVar = (emac) emag.a.createBuilder();
                                    Object obj = optional6.get();
                                    emacVar.copyOnWrite();
                                    emag emagVar = (emag) emacVar.instance;
                                    emagVar.c = ((emaf) obj).q;
                                    emagVar.b |= 1;
                                    boolean z6 = ((ciaj) cicrVar).a;
                                    emacVar.copyOnWrite();
                                    emag emagVar2 = (emag) emacVar.instance;
                                    emagVar2.b |= 64;
                                    emagVar2.i = z6;
                                    ((ciaj) cicrVar).f.ifPresent(new Consumer() { // from class: cias
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Consumer
                                        /* renamed from: accept */
                                        public final void z(Object obj2) {
                                            emac emacVar2 = emacVar;
                                            emacVar2.copyOnWrite();
                                            emag emagVar3 = (emag) emacVar2.instance;
                                            emag emagVar4 = emag.a;
                                            emagVar3.b |= 2;
                                            emagVar3.d = true;
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                            return Consumer$CC.$default$andThen(this, consumer);
                                        }
                                    });
                                    Optional optional7 = ((ciaj) cicrVar).d;
                                    optional7.ifPresent(new Consumer() { // from class: ciat
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Consumer
                                        /* renamed from: accept */
                                        public final void z(Object obj2) {
                                            emac emacVar2 = emacVar;
                                            emacVar2.copyOnWrite();
                                            emag emagVar3 = (emag) emacVar2.instance;
                                            emag emagVar4 = emag.a;
                                            emagVar3.b |= 8;
                                            emagVar3.f = true;
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                            return Consumer$CC.$default$andThen(this, consumer);
                                        }
                                    });
                                    Optional map2 = ((ciaj) cicrVar).h;
                                    map2.ifPresent(new Consumer() { // from class: ciau
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Consumer
                                        /* renamed from: accept */
                                        public final void z(Object obj2) {
                                            emac emacVar2 = emacVar;
                                            emacVar2.copyOnWrite();
                                            emag emagVar3 = (emag) emacVar2.instance;
                                            emag emagVar4 = emag.a;
                                            emagVar3.b |= 16;
                                            emagVar3.g = true;
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                            return Consumer$CC.$default$andThen(this, consumer);
                                        }
                                    });
                                    ((ciaj) cicrVar).j.ifPresent(new Consumer() { // from class: ciaw
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Consumer
                                        /* renamed from: accept */
                                        public final void z(Object obj2) {
                                            emac emacVar2 = emacVar;
                                            emacVar2.copyOnWrite();
                                            emag emagVar3 = (emag) emacVar2.instance;
                                            emag emagVar4 = emag.a;
                                            emagVar3.b |= 4;
                                            emagVar3.e = true;
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                            return Consumer$CC.$default$andThen(this, consumer);
                                        }
                                    });
                                    Optional optionalOf = Optional.of(emacVar);
                                    try {
                                        fcsuVar = this.i;
                                        ((aipo) fcsuVar.b()).b("Bugle.Rcs.Groups.Conversation.Resolution.Latency");
                                        optionalX = cicr.x(cicrVar);
                                        optionalEmpty = Optional.empty();
                                    } catch (Throwable th2) {
                                        th = th2;
                                        str2 = "Bugle.Rcs.Groups.Conversation.Resolution.Latency";
                                    }
                                    if (!optionalX.isPresent()) {
                                        if (!optional7.isPresent()) {
                                            eieuVar2 = eieuVarK;
                                            z5 = false;
                                        }
                                        ejwl.b(z5, "Looking for an existing group conversation without group ID or RCS session ID.");
                                        if (map2.isPresent()) {
                                            map2 = ((ciaj) cicrVar).e.map(new Function() { // from class: cico
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                /* renamed from: andThen */
                                                public final /* synthetic */ Function mo536andThen(Function function) {
                                                    return Function$CC.$default$andThen(this, function);
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                public final Object apply(Object obj2) {
                                                    return ((GroupInfo) obj2).a;
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                public final /* synthetic */ Function compose(Function function) {
                                                    return Function$CC.$default$compose(this, function);
                                                }
                                            });
                                        }
                                        ciac ciacVar = new ciac();
                                        String[] strArr = botm.a;
                                        final botl botlVar = new botl();
                                        z2 = z;
                                        botlVar.y(6);
                                        optional7.ifPresent(new Consumer() { // from class: ciax
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Consumer
                                            /* renamed from: accept */
                                            public final void z(Object obj2) {
                                                botlVar.J(((Long) obj2).longValue());
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                                return Consumer$CC.$default$andThen(this, consumer);
                                            }
                                        });
                                        optionalX.ifPresent(new Consumer() { // from class: ciay
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Consumer
                                            /* renamed from: accept */
                                            public final void z(Object obj2) {
                                                botlVar.E((String) obj2);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                                return Consumer$CC.$default$andThen(this, consumer);
                                            }
                                        });
                                        optionalEmpty.ifPresent(new Consumer() { // from class: ciaz
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Consumer
                                            /* renamed from: accept */
                                            public final void z(Object obj2) {
                                                botlVar.D((String) obj2);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                                return Consumer$CC.$default$andThen(this, consumer);
                                            }
                                        });
                                        ekgb ekgbVarE2 = e(botlVar);
                                        ekgbVarE = cibv.e(ekgbVarE2);
                                        if (ekgbVarE == null) {
                                            ciacVar.a = ekgbVarE;
                                            cqce cqceVar = c;
                                            cqbd cqbdVarA = cqceVar.a();
                                            Optional optional8 = optionalEmpty3;
                                            cqbdVarA.I("Group database query with all parameters result count:");
                                            cqbdVarA.G(ekgbVarE2.size());
                                            cqbdVarA.r();
                                            try {
                                                if (ekgbVarE2.size() != 1 && optional7.isPresent() && optionalX.isPresent()) {
                                                    final botl botlVar2 = new botl();
                                                    botlVar2.y(6);
                                                    botlVar2.E((String) optionalX.get());
                                                    optionalEmpty.ifPresent(new Consumer() { // from class: ciaz
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // java.util.function.Consumer
                                                        /* renamed from: accept */
                                                        public final void z(Object obj2) {
                                                            botlVar2.D((String) obj2);
                                                        }

                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                                            return Consumer$CC.$default$andThen(this, consumer);
                                                        }
                                                    });
                                                    ekgb ekgbVarE3 = e(botlVar2);
                                                    ciacVar.b = Optional.of(cibv.e(ekgbVarE3));
                                                    cqbd cqbdVarA2 = cqceVar.a();
                                                    cqbdVarA2.I("Group database query with only global identifiers result count:");
                                                    cqbdVarA2.G(ekgbVarE3.size());
                                                    cqbdVarA2.r();
                                                    if (ekgbVarE3.size() != 1) {
                                                        botl botlVar3 = new botl();
                                                        botlVar3.y(6);
                                                        ekgbVar3 = ekgbVar;
                                                        botlVar3.J(((Long) optional7.get()).longValue());
                                                        botlVar3.G();
                                                        botlVar3.j(2);
                                                        ekgb ekgbVarE4 = e(botlVar3);
                                                        ciacVar.c = Optional.of(cibv.e(ekgbVarE4));
                                                        cqbd cqbdVarA3 = cqceVar.a();
                                                        cqbdVarA3.I("Group database query with only session ID result count:");
                                                        cqbdVarA3.G(ekgbVarE4.size());
                                                        cqbdVarA3.r();
                                                    }
                                                    if (optionalX.isPresent() || f(ciacVar.a(), Optional.empty()).size() <= 1) {
                                                        str = "getOrCreateConversationIdAndThreadIdForGroups";
                                                        optional2 = optional7;
                                                        optional3 = optionalOf;
                                                    } else {
                                                        String str5 = (String) optionalX.get();
                                                        String str6 = (String) map2.orElse(null);
                                                        try {
                                                            ((aipo) fcsuVar.b()).b("Bugle.Rcs.Groups.Conversation.Resolution.BugleSideTelephonyRecipientsProcessing.Latency");
                                                            ciux ciuxVar = this.g;
                                                            ekgi ekgiVar = new ekgi();
                                                            Map mapF = ciuxVar.b.F();
                                                            ?? IsEmpty = mapF.isEmpty();
                                                            if (IsEmpty != 0) {
                                                                ekgpVarC = ekgiVar.c();
                                                                str = "getOrCreateConversationIdAndThreadIdForGroups";
                                                                optional2 = optional7;
                                                                optional3 = optionalOf;
                                                                str3 = IsEmpty;
                                                            } else {
                                                                if (str6 == null) {
                                                                    r25 = mapF;
                                                                    str = "getOrCreateConversationIdAndThreadIdForGroups";
                                                                    ciuxVar.d.c("Bugle.Rcs.Groups.Conversation.Resolution.BugleSideTelephonyRecipientsProcessing.Ignore.GroupName.Counts");
                                                                } else {
                                                                    str = "getOrCreateConversationIdAndThreadIdForGroups";
                                                                    r25 = mapF;
                                                                }
                                                                Iterator it = r25.entrySet().iterator();
                                                                while (it.hasNext()) {
                                                                    Map.Entry entry = (Map.Entry) it.next();
                                                                    Iterator it2 = it;
                                                                    alqm alqmVar = (alqm) entry.getValue();
                                                                    cczv cczvVar = alvx.a;
                                                                    r25 = (Boolean) new alvr().get();
                                                                    ciur ciurVarA = ciuxVar.c.a(ejwk.b(alqmVar.k(r25.booleanValue())));
                                                                    if (ciurVarA != null && ((ciun) ciurVarA).c.equals(str5) && (str6 == null || ((ciun) ciurVarA).a.equals(str6))) {
                                                                        ekrw ekrwVarN = ciux.a.n();
                                                                        r25 = ciuxVar;
                                                                        ekrwVarN.X(cqnc.u, new cnqj(((Long) entry.getKey()).longValue()));
                                                                        ekrwVarN.X(cqnc.N, str5);
                                                                        ((eksl) ekrwVarN.h("com/google/android/apps/messaging/shared/rcs/groups/telephony/RcsGroupTelephonyRecipientsManager", "getTelephonyThreadIdToRcsGroupTelephonyDataMap", 173, "RcsGroupTelephonyRecipientsManager.java")).q("Found a matching Telephony RCS group.");
                                                                        ekgiVar.i((Long) entry.getKey(), ciurVarA);
                                                                        ciuxVar = r25;
                                                                        it = it2;
                                                                        str6 = str6;
                                                                        optional7 = optional7;
                                                                        optionalOf = optionalOf;
                                                                    } else {
                                                                        it = it2;
                                                                    }
                                                                }
                                                                optional2 = optional7;
                                                                optional3 = optionalOf;
                                                                ekgpVarC = ekgiVar.c();
                                                                str3 = r25;
                                                            }
                                                            ekqg ekqgVarListIterator = ekgpVarC.entrySet().listIterator();
                                                            while (ekqgVarListIterator.hasNext()) {
                                                                Map.Entry entry2 = (Map.Entry) ekqgVarListIterator.next();
                                                                Long l = (Long) entry2.getKey();
                                                                l.longValue();
                                                                cqbd cqbdVarA4 = cqceVar.a();
                                                                cqbdVarA4.F("telephonyThreadId", "id", l);
                                                                cqbdVarA4.g(str5);
                                                                cqbdVarA4.D("ConversationName", ((ciur) entry2.getValue()).a());
                                                                cqbdVarA4.k(((ciur) entry2.getValue()).c());
                                                                cqbdVarA4.I("Conversation matched for query parameters");
                                                                cqbdVarA4.r();
                                                            }
                                                            ekgb ekgbVarG = ekgpVarC.keySet().g();
                                                            ((aipo) this.i.b()).k("Bugle.Rcs.Groups.Conversation.Resolution.BugleSideTelephonyRecipientsProcessing.Latency");
                                                            ciacVar.d = Optional.of((ekgb) Collection.EL.stream(ekgbVarG).map(new Function() { // from class: cibs
                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // java.util.function.Function
                                                                /* renamed from: andThen */
                                                                public final /* synthetic */ Function mo536andThen(Function function) {
                                                                    return Function$CC.$default$andThen(this, function);
                                                                }

                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // java.util.function.Function
                                                                public final Object apply(Object obj2) {
                                                                    final long jLongValue = ((Long) obj2).longValue();
                                                                    return new ciae(ejxx.a(new ejxr() { // from class: cibx
                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                        @Override // defpackage.ejxr
                                                                        public final Object get() {
                                                                            botb botbVarE = botm.e();
                                                                            botbVarE.A("getConversationIdFromThreadId");
                                                                            botbVarE.g(new Function() { // from class: cibi
                                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                @Override // java.util.function.Function
                                                                                /* renamed from: andThen */
                                                                                public final /* synthetic */ Function mo536andThen(Function function) {
                                                                                    return Function$CC.$default$andThen(this, function);
                                                                                }

                                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                @Override // java.util.function.Function
                                                                                public final Object apply(Object obj3) {
                                                                                    return ((bopp) obj3).a;
                                                                                }

                                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                public final /* synthetic */ Function compose(Function function) {
                                                                                    return Function$CC.$default$compose(this, function);
                                                                                }
                                                                            });
                                                                            final long j = jLongValue;
                                                                            botbVarE.i(new Function() { // from class: cibj
                                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                @Override // java.util.function.Function
                                                                                /* renamed from: andThen */
                                                                                public final /* synthetic */ Function mo536andThen(Function function) {
                                                                                    return Function$CC.$default$andThen(this, function);
                                                                                }

                                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                @Override // java.util.function.Function
                                                                                public final Object apply(Object obj3) {
                                                                                    botl botlVar4 = (botl) obj3;
                                                                                    botlVar4.L(cnqj.b(j));
                                                                                    return botlVar4;
                                                                                }

                                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                public final /* synthetic */ Function compose(Function function) {
                                                                                    return Function$CC.$default$compose(this, function);
                                                                                }
                                                                            });
                                                                            return ((bojh) botbVarE.b().m()).C();
                                                                        }
                                                                    }), jLongValue);
                                                                }

                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                public final /* synthetic */ Function compose(Function function) {
                                                                    return Function$CC.$default$compose(this, function);
                                                                }
                                                            }).collect(ekcv.a));
                                                            cqbd cqbdVarA5 = c.a();
                                                            cqbdVarA5.I("Bugle side Telephony recipients processing result count:");
                                                            cqbdVarA5.G(ekgbVarG.size());
                                                            cqbdVarA5.r();
                                                        } catch (Throwable th3) {
                                                            ((aipo) this.i.b()).k("Bugle.Rcs.Groups.Conversation.Resolution.BugleSideTelephonyRecipientsProcessing.Latency");
                                                            throw th3;
                                                        }
                                                    }
                                                    cibvVarA = ciacVar.a();
                                                    ekgbVar4 = ((ciad) cibvVarA).a;
                                                    if (ekgbVar4.isEmpty()) {
                                                        if (ekgbVar4.size() > 1) {
                                                            long jLongValue = ((Long) ((ciaj) cicrVar).d.orElse(-1L)).longValue();
                                                            String str7 = (String) ((ciaj) cicrVar).f.orElse(null);
                                                            if (jLongValue != -1) {
                                                                this.h.c("Bugle.Datamodel.DuplicateSessionIds.Counts");
                                                            }
                                                            if (str7 != null) {
                                                                this.h.c("Bugle.Datamodel.DuplicateGroupIds.Counts");
                                                            }
                                                        } else if (((String) ((ciaj) cicrVar).f.orElse(null)) != null) {
                                                            this.h.c("Bugle.Datamodel.SingleGroupIds.Counts");
                                                        }
                                                    } else if (((String) ((ciaj) cicrVar).f.orElse(null)) != null) {
                                                        this.h.c("Bugle.Datamodel.MissingGroupIds.Counts");
                                                    }
                                                    optional4 = ((ciad) cibvVarA).b;
                                                    if (optional4.isPresent()) {
                                                        ains ainsVar = this.h;
                                                        ainsVar.c("Bugle.Rcs.Groups.Conversation.Resolution.DatabaseFallback.Counts");
                                                        ainsVar.e("Bugle.Rcs.Groups.Conversation.Resolution.DatabaseFallback.GroupIdentifiers.Matches", ((ekgb) optional4.get()).size());
                                                        Optional optional9 = ((ciad) cibvVarA).c;
                                                        if (optional9.isPresent()) {
                                                            ainsVar.e("Bugle.Rcs.Groups.Conversation.Resolution.DatabaseFallback.RcsSessionId.Matches", ((ekgb) optional9.get()).size());
                                                        }
                                                    }
                                                    if (((ciad) cibvVarA).d.isPresent()) {
                                                        this.h.c("Bugle.Rcs.Groups.Conversation.Resolution.BugleSideTelephonyRecipientsProcessing.Counts");
                                                    }
                                                    Optional optional10 = optional3;
                                                    ekgbVarF = f(cibvVarA, optional10);
                                                    long jLongValue2 = ((Long) ((ciaj) cicrVar).d.orElse(-1L)).longValue();
                                                    String str8 = (String) cicr.x(cicrVar).orElse(null);
                                                    map = ((ciaj) cicrVar).g;
                                                    if (!map.isPresent()) {
                                                        map = ((ciaj) cicrVar).e.map(new Function() { // from class: cicp
                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // java.util.function.Function
                                                            /* renamed from: andThen */
                                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                                return Function$CC.$default$andThen(this, function);
                                                            }

                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // java.util.function.Function
                                                            public final Object apply(Object obj2) {
                                                                return ((GroupInfo) obj2).d;
                                                            }

                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            public final /* synthetic */ Function compose(Function function) {
                                                                return Function$CC.$default$compose(this, function);
                                                            }
                                                        });
                                                    }
                                                    String str9 = (String) map.orElse(null);
                                                    if (ekgbVarF.isEmpty()) {
                                                        String str10 = "Bugle.Rcs.Groups.Conversation.Resolution.Latency";
                                                        if (ekgbVarF.size() > 1) {
                                                            cqce cqceVar2 = c;
                                                            cqbd cqbdVarE = cqceVar2.e();
                                                            cqbdVarE.i(jLongValue2);
                                                            cqbdVarE.I("More than one conversation found");
                                                            cqbdVarE.I("group id: ");
                                                            cqbdVarE.I(str8);
                                                            cqbdVarE.I("conference uri: ");
                                                            cqbdVarE.I(str9);
                                                            cqbdVarE.r();
                                                            this.h.e("Bugle.Rcs.Groups.Conversation.Resolution.NumberOfConversationsMatched", ekgbVarF.size());
                                                            Optional optionalMax = Collection.EL.stream(ekgbVarF).max(Comparator.CC.comparingLong(new ToLongFunction() { // from class: ciap
                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // java.util.function.ToLongFunction
                                                                public final long applyAsLong(Object obj2) {
                                                                    return ((ciby) obj2).a();
                                                                }
                                                            }));
                                                            str4 = str10;
                                                            if (optionalMax.isPresent()) {
                                                                cpebVarC = ((ciby) optionalMax.get()).c();
                                                                cqbd cqbdVarA6 = cqceVar2.a();
                                                                cqbdVarA6.n(cpebVarC.c());
                                                                cqbdVarA6.c(((cpdx) cpebVarC).a);
                                                                cqbdVarA6.I("Returning max matching thread ID");
                                                                cqbdVarA6.r();
                                                                str3 = str10;
                                                            }
                                                        } else {
                                                            this.h.e("Bugle.Rcs.Groups.Conversation.Resolution.NumberOfConversationsMatched", 1);
                                                            cpebVarC = ((ciby) ekgbVarF.get(0)).c();
                                                            str3 = str10;
                                                        }
                                                        if (cpebVarC != null) {
                                                            ArrayList arrayList = new ArrayList(ekgbVar4);
                                                            ekgb ekgbVar6 = ekoe.a;
                                                            arrayList.addAll((java.util.Collection) optional4.orElse(ekgbVar6));
                                                            arrayList.addAll((java.util.Collection) ((ciad) cibvVarA).c.orElse(ekgbVar6));
                                                            if (Collection.EL.stream(arrayList).map(new Function() { // from class: cibr
                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // java.util.function.Function
                                                                /* renamed from: andThen */
                                                                public final /* synthetic */ Function mo536andThen(Function function) {
                                                                    return Function$CC.$default$andThen(this, function);
                                                                }

                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // java.util.function.Function
                                                                public final Object apply(Object obj2) {
                                                                    return ((ciby) obj2).b();
                                                                }

                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                public final /* synthetic */ Function compose(Function function) {
                                                                    return Function$CC.$default$compose(this, function);
                                                                }
                                                            }).distinct().count() > 1) {
                                                                final ArrayList arrayList2 = new ArrayList();
                                                                optional2.ifPresent(new Consumer() { // from class: cibc
                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    @Override // java.util.function.Consumer
                                                                    /* renamed from: accept */
                                                                    public final void z(Object obj2) {
                                                                        String[] strArr2 = botm.a;
                                                                        botl botlVar4 = new botl();
                                                                        botlVar4.J(((Long) obj2).longValue());
                                                                        botlVar4.j(2);
                                                                        arrayList2.add(botlVar4);
                                                                    }

                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                                                        return Consumer$CC.$default$andThen(this, consumer);
                                                                    }
                                                                });
                                                                optionalX.ifPresent(new Consumer() { // from class: cibd
                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    @Override // java.util.function.Consumer
                                                                    /* renamed from: accept */
                                                                    public final void z(Object obj2) {
                                                                        String[] strArr2 = botm.a;
                                                                        botl botlVar4 = new botl();
                                                                        botlVar4.E((String) obj2);
                                                                        arrayList2.add(botlVar4);
                                                                    }

                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                                                        return Consumer$CC.$default$andThen(this, consumer);
                                                                    }
                                                                });
                                                                optionalEmpty.ifPresent(new Consumer() { // from class: cibe
                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    @Override // java.util.function.Consumer
                                                                    /* renamed from: accept */
                                                                    public final void z(Object obj2) {
                                                                        String[] strArr2 = botm.a;
                                                                        botl botlVar4 = new botl();
                                                                        botlVar4.D((String) obj2);
                                                                        arrayList2.add(botlVar4);
                                                                    }

                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                                                        return Consumer$CC.$default$andThen(this, consumer);
                                                                    }
                                                                });
                                                                bote boteVar = new bote();
                                                                boteVar.ap("setOtherMatchingRcsGroupConversationsAsForked");
                                                                boteVar.ad(new Function() { // from class: cibf
                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    @Override // java.util.function.Function
                                                                    /* renamed from: andThen */
                                                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                                                        return Function$CC.$default$andThen(this, function);
                                                                    }

                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    @Override // java.util.function.Function
                                                                    public final Object apply(Object obj2) {
                                                                        botl botlVar4 = (botl) obj2;
                                                                        botlVar4.w(((cpdx) cpebVarC).a);
                                                                        List list = arrayList2;
                                                                        botlVar4.aq((botl[]) list.toArray(new botl[list.size()]));
                                                                        int[] iArr = {3};
                                                                        int iIntValue = botm.g().intValue();
                                                                        if (iIntValue < 10006) {
                                                                            dqru.x("join_state", iIntValue);
                                                                        }
                                                                        botlVar4.ap(new dqpm("conversations.join_state", 4, botl.at(iArr), true));
                                                                        return botlVar4;
                                                                    }

                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    public final /* synthetic */ Function compose(Function function) {
                                                                        return Function$CC.$default$compose(this, function);
                                                                    }
                                                                });
                                                                boteVar.A(6);
                                                                int iE = boteVar.b().e();
                                                                cqbd cqbdVarA7 = c.a();
                                                                cqbdVarA7.G(iE);
                                                                cqbdVarA7.I("conversations set as forked, with resolved conversation ID:");
                                                                cqbdVarA7.I(((cpdx) cpebVarC).a);
                                                                cqbdVarA7.r();
                                                            }
                                                        }
                                                        ((aipo) this.i.b()).k(str3);
                                                        cpebVarD = cpebVarC;
                                                        ekgbVar2 = ekgbVar3;
                                                        optional = optional8;
                                                        awgiVar2 = awgiVar;
                                                        optionalEmpty2 = optional10;
                                                    } else {
                                                        cqbd cqbdVarE2 = c.e();
                                                        cqbdVarE2.i(jLongValue2);
                                                        cqbdVarE2.I("No conversations found");
                                                        cqbdVarE2.I("group id: ");
                                                        cqbdVarE2.I(str8);
                                                        cqbdVarE2.I("conference uri: ");
                                                        cqbdVarE2.I(str9);
                                                        cqbdVarE2.r();
                                                        this.h.e("Bugle.Rcs.Groups.Conversation.Resolution.NumberOfConversationsMatched", 0);
                                                        str4 = "Bugle.Rcs.Groups.Conversation.Resolution.Latency";
                                                    }
                                                    cpebVarC = null;
                                                    str3 = str4;
                                                    if (cpebVarC != null) {
                                                    }
                                                    ((aipo) this.i.b()).k(str3);
                                                    cpebVarD = cpebVarC;
                                                    ekgbVar2 = ekgbVar3;
                                                    optional = optional8;
                                                    awgiVar2 = awgiVar;
                                                    optionalEmpty2 = optional10;
                                                }
                                                if (ekgbVarF.isEmpty()) {
                                                }
                                                cpebVarC = null;
                                                str3 = str4;
                                                if (cpebVarC != null) {
                                                }
                                                ((aipo) this.i.b()).k(str3);
                                                cpebVarD = cpebVarC;
                                                ekgbVar2 = ekgbVar3;
                                                optional = optional8;
                                                awgiVar2 = awgiVar;
                                                optionalEmpty2 = optional10;
                                            } catch (Throwable th4) {
                                                th = th4;
                                                str2 = str3;
                                            }
                                            ekgbVar3 = ekgbVar;
                                            if (optionalX.isPresent()) {
                                            }
                                            str = "getOrCreateConversationIdAndThreadIdForGroups";
                                            optional2 = optional7;
                                            optional3 = optionalOf;
                                            cibvVarA = ciacVar.a();
                                            ekgbVar4 = ((ciad) cibvVarA).a;
                                            if (ekgbVar4.isEmpty()) {
                                            }
                                            optional4 = ((ciad) cibvVarA).b;
                                            if (optional4.isPresent()) {
                                            }
                                            if (((ciad) cibvVarA).d.isPresent()) {
                                            }
                                            Optional optional102 = optional3;
                                            ekgbVarF = f(cibvVarA, optional102);
                                            long jLongValue22 = ((Long) ((ciaj) cicrVar).d.orElse(-1L)).longValue();
                                            String str82 = (String) cicr.x(cicrVar).orElse(null);
                                            map = ((ciaj) cicrVar).g;
                                            if (!map.isPresent()) {
                                            }
                                            String str92 = (String) map.orElse(null);
                                        } else {
                                            str2 = "Bugle.Rcs.Groups.Conversation.Resolution.Latency";
                                            try {
                                                throw new NullPointerException("Null allParameterResults");
                                            } catch (Throwable th5) {
                                                th = th5;
                                            }
                                        }
                                        ((aipo) this.i.b()).k(str2);
                                        throw th;
                                    }
                                    eieuVar2 = eieuVarK;
                                    ejwl.b(z5, "Looking for an existing group conversation without group ID or RCS session ID.");
                                    if (map2.isPresent()) {
                                    }
                                    ciac ciacVar2 = new ciac();
                                    String[] strArr2 = botm.a;
                                    final botl botlVar4 = new botl();
                                    z2 = z;
                                    botlVar4.y(6);
                                    optional7.ifPresent(new Consumer() { // from class: ciax
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Consumer
                                        /* renamed from: accept */
                                        public final void z(Object obj2) {
                                            botlVar4.J(((Long) obj2).longValue());
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                            return Consumer$CC.$default$andThen(this, consumer);
                                        }
                                    });
                                    optionalX.ifPresent(new Consumer() { // from class: ciay
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Consumer
                                        /* renamed from: accept */
                                        public final void z(Object obj2) {
                                            botlVar4.E((String) obj2);
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                            return Consumer$CC.$default$andThen(this, consumer);
                                        }
                                    });
                                    optionalEmpty.ifPresent(new Consumer() { // from class: ciaz
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Consumer
                                        /* renamed from: accept */
                                        public final void z(Object obj2) {
                                            botlVar4.D((String) obj2);
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                            return Consumer$CC.$default$andThen(this, consumer);
                                        }
                                    });
                                    ekgb ekgbVarE22 = e(botlVar4);
                                    ekgbVarE = cibv.e(ekgbVarE22);
                                    if (ekgbVarE == null) {
                                    }
                                    ((aipo) this.i.b()).k(str2);
                                    throw th;
                                }
                                str = "getOrCreateConversationIdAndThreadIdForGroups";
                                eieuVar2 = eieuVarK;
                                z2 = z;
                                Optional optional11 = optionalEmpty3;
                                ekgb ekgbVar7 = ekgbVar;
                                if (((Boolean) avos.a.e()).booleanValue()) {
                                    Optional optional12 = ((ciaj) cicrVar).l;
                                    ejwl.a(optional12.isPresent());
                                    ejwl.a(optional12.get().size() > 0);
                                    final Optional optionalN = ((avpc) this.j.b()).n(((alrj) this.n.b()).q((ParticipantsTable.BindData) optional12.get().get(0)));
                                    cpebVarD = optionalN.isPresent() ? new cpdx((ConversationIdType) optionalN.get(), new eygg() { // from class: cibh
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.eygg
                                        public final Object b() {
                                            return this.a.b((ConversationIdType) optionalN.get());
                                        }
                                    }) : null;
                                    ekgbVar2 = ekgbVar7;
                                    optional = optional11;
                                    awgiVar2 = awgiVar;
                                } else {
                                    Optional optional13 = ((ciaj) cicrVar).l;
                                    ejwl.b(optional13.isPresent(), "Participant must not be null when retrieving an existing one to one conversation.");
                                    ejwl.b(optional13.get().size() == 1, "There should only be one participant when retrieving an existing one to one conversation.");
                                    String strT = ((ParticipantsTable.BindData) optional13.get().get(0)).T();
                                    if (ejwk.c(strT)) {
                                        ekrw ekrwVarJ = d.j();
                                        ekrwVarJ.X(eksq.a, "BugleDataModel");
                                        ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/rcs/conversation/DefaultRcsConversationAndThreadIdGetterImpl", "getConversationIdAndThreadIdForExistingOneToOne", 360, "DefaultRcsConversationAndThreadIdGetterImpl.java")).q("[DefaultRcsConversationAndThreadIdGetter] Looking for an existing one to one conversation but participant's normalized destination is empty");
                                        ekgbVar2 = ekgbVar7;
                                        optional = optional11;
                                        awgiVar2 = awgiVar;
                                    } else {
                                        String[] strArr3 = botm.a;
                                        botl botlVar5 = new botl();
                                        botlVar5.C(strT);
                                        ekgb ekgbVarE5 = e(botlVar5);
                                        if (((Boolean) avow.d.e()).booleanValue()) {
                                            boolean z7 = ekgbVarE5.size() != 1;
                                            optional = optional11;
                                            ekgbVar2 = ekgbVar7;
                                            awgiVar2 = awgiVar;
                                            auvh.h(awgh.a(z7 ? barn.a : ((bojh) ekgbVarE5.get(0)).C(), z7, emum.RECEIVE_RCS_MESSAGE_ONE_ON_ONE, z2, optional11, ekgbVar7, awgiVar));
                                        } else {
                                            ekgbVar2 = ekgbVar7;
                                            optional = optional11;
                                            awgiVar2 = awgiVar;
                                        }
                                        if (ekgbVarE5.isEmpty()) {
                                            cqbd cqbdVarE3 = c.e();
                                            cqbdVarE3.k(strT);
                                            cqbdVarE3.I("Found no existing conversation for one to one RCS.");
                                            cqbdVarE3.r();
                                        } else if (ekgbVarE5.size() > 1) {
                                            cqbd cqbdVarE4 = c.e();
                                            cqbdVarE4.k(strT);
                                            cqbdVarE4.I("Found more than one conversation for one to one RCS.");
                                            cqbdVarE4.r();
                                        } else {
                                            cpebVarD = cpeb.d(((bojh) ekgbVarE5.get(0)).C(), ((bojh) ekgbVarE5.get(0)).N());
                                        }
                                    }
                                    cpebVarD = null;
                                }
                                if (((ciaj) cicrVar).a && cpebVarD == null) {
                                    if (((ciaj) cicrVar).c) {
                                        final cicl ciclVar = this.f;
                                        long jLongValue3 = ((Long) ((ciaj) cicrVar).d.orElse(-1L)).longValue();
                                        GroupInfo groupInfo = (GroupInfo) ((ciaj) cicrVar).e.orElseGet(new Supplier() { // from class: cicd
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, java.util.List] */
                                            @Override // java.util.function.Supplier
                                            public final Object get() {
                                                ciaj ciajVar = (ciaj) cicrVar;
                                                Optional optional14 = ciajVar.f;
                                                eksp ekspVar = cicl.a;
                                                ejwl.b(optional14.isPresent(), "RCS group ID must be provided when getting or creating a group conversation");
                                                Optional optional15 = ciajVar.l;
                                                ejwl.b(optional15.isPresent(), "RCS group participants must be provided when getting or creating a group conversation");
                                                final GroupInfo groupInfo2 = new GroupInfo();
                                                groupInfo2.a((String) optional14.get());
                                                ciajVar.g.ifPresent(new Consumer() { // from class: cicg
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // java.util.function.Consumer
                                                    /* renamed from: accept */
                                                    public final void z(Object obj2) {
                                                        groupInfo2.d = (String) obj2;
                                                    }

                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                                        return Consumer$CC.$default$andThen(this, consumer);
                                                    }
                                                });
                                                groupInfo2.a = (String) ciajVar.h.orElse(null);
                                                ?? r0 = optional15.get();
                                                int i2 = ekgb.d;
                                                ekfw ekfwVar = new ekfw();
                                                Iterator it3 = r0.iterator();
                                                while (it3.hasNext()) {
                                                    String strT2 = ((ParticipantsTable.BindData) it3.next()).T();
                                                    if (strT2 != null) {
                                                        ekfwVar.h(new UserInfo(strT2));
                                                    }
                                                }
                                                groupInfo2.b = ekfwVar.g();
                                                return groupInfo2;
                                            }
                                        });
                                        eksp ekspVar = cicl.a;
                                        ekrw ekrwVarN2 = ekspVar.n();
                                        ekrz ekrzVar = cqnc.N;
                                        ekrwVarN2.X(ekrzVar, groupInfo.c);
                                        String str11 = str;
                                        ((eksl) ekrwVarN2.h("com/google/android/apps/messaging/shared/rcs/conversation/RcsConversationAndThreadIdCreatorLegacy", str11, 144, "RcsConversationAndThreadIdCreatorLegacy.java")).q("Get or create conversation and thread ID for group chat.");
                                        if (((Boolean) avos.a.e()).booleanValue()) {
                                            cnqjVarF = ((ciaj) cicrVar).p;
                                            zC = cnqjVarF.c();
                                        } else {
                                            cnqjVarF = ((chvp) ciclVar.e.b()).f(jLongValue3, groupInfo);
                                            ekgb ekgbVarV = ((bakt) ciclVar.c.b()).v(cnqjVarF);
                                            if (ekgbVarV.isEmpty()) {
                                                ekrw ekrwVarN3 = ekspVar.n();
                                                ekrwVarN3.X(cqnc.u, cnqjVarF);
                                                ((eksl) ekrwVarN3.h("com/google/android/apps/messaging/shared/rcs/conversation/RcsConversationAndThreadIdCreatorLegacy", "conversationExistsByThreadId", 236, "RcsConversationAndThreadIdCreatorLegacy.java")).q("No existing conversations found for thread ID.");
                                                zC = false;
                                            } else {
                                                Collection.EL.stream(ekgbVarV).forEach(new Consumer() { // from class: cice
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // java.util.function.Consumer
                                                    /* renamed from: accept */
                                                    public final void z(Object obj2) {
                                                        ekrw ekrwVarN4 = cicl.a.n();
                                                        ekrwVarN4.X(cqnc.r, ((ConversationIdType) obj2).toString());
                                                        ekrwVarN4.X(cqnc.u, cnqjVarF);
                                                        ((eksl) ekrwVarN4.h("com/google/android/apps/messaging/shared/rcs/conversation/RcsConversationAndThreadIdCreatorLegacy", "conversationExistsByThreadId", 247, "RcsConversationAndThreadIdCreatorLegacy.java")).q("Existing conversation found for thread ID.");
                                                    }

                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                                        return Consumer$CC.$default$andThen(this, consumer);
                                                    }
                                                });
                                                zC = true;
                                            }
                                        }
                                        if (groupInfo.b.isEmpty() && !zC) {
                                            ekrw ekrwVarN4 = ekspVar.n();
                                            ekrwVarN4.X(ekrzVar, groupInfo.c);
                                            ((eksl) ekrwVarN4.h("com/google/android/apps/messaging/shared/rcs/conversation/RcsConversationAndThreadIdCreatorLegacy", str11, 159, "RcsConversationAndThreadIdCreatorLegacy.java")).q("Attempting to create a conversation with 0 participants.");
                                            ciclVar.g.c("Bugle.Rcs.Group.NewConversationWithNoParticipants.Count");
                                        }
                                        cnqj cnqjVar = cnqjVarF;
                                        chwq chwqVar = ciclVar.d;
                                        Optional optional14 = ((ciaj) cicrVar).s;
                                        int i2 = ((ciaj) cicrVar).o;
                                        Optional optionalOr = ((ciaj) cicrVar).k.or(new Supplier() { // from class: cich
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Supplier
                                            public final Object get() {
                                                cicr cicrVar2 = cicrVar;
                                                final cicl ciclVar2 = ciclVar;
                                                try {
                                                    return ((ciaj) cicrVar2).j.map(new Function() { // from class: cicf
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // java.util.function.Function
                                                        /* renamed from: andThen */
                                                        public final /* synthetic */ Function mo536andThen(Function function) {
                                                            return Function$CC.$default$andThen(this, function);
                                                        }

                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // java.util.function.Function
                                                        public final Object apply(Object obj2) {
                                                            return ((asqx) ciclVar2.j.b()).c((String) obj2);
                                                        }

                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        public final /* synthetic */ Function compose(Function function) {
                                                            return Function$CC.$default$compose(this, function);
                                                        }
                                                    });
                                                } catch (asrb e) {
                                                    ((eksl) ((eksl) ((eksl) cicl.a.j()).g(e)).h("com/google/android/apps/messaging/shared/rcs/conversation/RcsConversationAndThreadIdCreatorLegacy", "getSelfEndpoint", (char) 205, "RcsConversationAndThreadIdCreatorLegacy.java")).q("Invalid rcsGroupSelfMsisdn.");
                                                    return Optional.empty();
                                                }
                                            }
                                        });
                                        boolean z8 = ((ciaj) cicrVar).q;
                                        int i3 = ((ciaj) cicrVar).v;
                                        Optional optional15 = ((ciaj) cicrVar).i;
                                        boolean z9 = zC;
                                        ConversationIdType conversationIdTypeE = chwqVar.E(jLongValue3, cnqjVar, groupInfo, optional14, i2, optionalOr, z8, i3, optional15);
                                        if (conversationIdTypeE.b()) {
                                            ciaf ciafVar = new ciaf();
                                            ciafVar.b(z9);
                                            cicjVarA = ciafVar.a();
                                        } else {
                                            String[] strArr4 = botm.a;
                                            bote boteVar2 = new bote();
                                            boteVar2.ap("updateRcsGroupMetadata");
                                            Optional optional16 = ((ciaj) cicrVar).m;
                                            if (optional16.isPresent()) {
                                                boteVar2.O((cigb) optional16.get());
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            Optional optional17 = ((ciaj) cicrVar).f;
                                            if (optional17.isPresent()) {
                                                boteVar2.Q((String) optional17.get());
                                                z3 = true;
                                            }
                                            Optional optional18 = ((ciaj) cicrVar).g;
                                            if (optional18.isPresent()) {
                                                boteVar2.N((String) optional18.get());
                                                z3 = true;
                                            }
                                            Optional optional19 = ((ciaj) cicrVar).j;
                                            if (optional19.isPresent()) {
                                                boteVar2.S((String) optional19.get());
                                                z3 = true;
                                            }
                                            if (optional15.isPresent()) {
                                                boteVar2.P((Uri) optional15.get());
                                            } else {
                                                if (z3) {
                                                }
                                                ciaf ciafVar2 = new ciaf();
                                                ciafVar2.a = Optional.of(cpeb.d(conversationIdTypeE, cnqjVar));
                                                ciafVar2.b(z9);
                                                cicjVarA = ciafVar2.a();
                                            }
                                            boteVar2.f(conversationIdTypeE);
                                            ciaf ciafVar22 = new ciaf();
                                            ciafVar22.a = Optional.of(cpeb.d(conversationIdTypeE, cnqjVar));
                                            ciafVar22.b(z9);
                                            cicjVarA = ciafVar22.a();
                                        }
                                        cpebVarD = (cpeb) ((ciag) cicjVarA).a.orElse(null);
                                        if (optionalEmpty2.isPresent()) {
                                            boolean z10 = ((ciag) cicjVarA).b;
                                            if (z10) {
                                                Object obj2 = optionalEmpty2.get();
                                                ((evsf) obj2).copyOnWrite();
                                                emag emagVar3 = (emag) ((emac) obj2).instance;
                                                emag emagVar4 = emag.a;
                                                emagVar3.h = 4;
                                                emagVar3.b |= 32;
                                            }
                                            boolean z11 = cpebVarD != null;
                                            if (cpebVarD == null) {
                                                cpebVarD2 = null;
                                            } else if (z10) {
                                                cpebVarD2 = cpebVarD;
                                            } else {
                                                cpebVarD2 = cpebVarD;
                                                z4 = true;
                                                g(z11, z4, optionalEmpty2);
                                            }
                                            z4 = false;
                                            g(z11, z4, optionalEmpty2);
                                        }
                                    } else if (((Boolean) avos.a.e()).booleanValue()) {
                                        final ParticipantsTable.BindData bindData = (ParticipantsTable.BindData) ((ciaj) cicrVar).l.get().get(0);
                                        bojh bojhVarB = ((avpc) this.j.b()).b(ejwk.b(bindData.T()), new fcsu() { // from class: cibb
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.fcsu
                                            public final Object b() {
                                                cibz cibzVar = this.a;
                                                cnqt cnqtVar = (cnqt) cibzVar.a.b();
                                                cnqj cnqjVar2 = new cnqj();
                                                ciaj ciajVar = (ciaj) cicrVar;
                                                bara baraVarD = cnqtVar.d(null, bindData, cnqjVar2, false, ciajVar.t, ciajVar.u);
                                                if (!cibzVar.b.a()) {
                                                    return baraVarD;
                                                }
                                                final baqz baqzVarD = baraVarD.d();
                                                ciajVar.s.ifPresent(new Consumer() { // from class: ciaq
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // java.util.function.Consumer
                                                    /* renamed from: accept */
                                                    public final void z(Object obj3) {
                                                        baqzVarD.j((awjl) obj3);
                                                    }

                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                                        return Consumer$CC.$default$andThen(this, consumer);
                                                    }
                                                });
                                                return baqzVarD.y();
                                            }
                                        });
                                        cnqj cnqjVarA = ((avmr) this.l.b()).a(bojhVarB.C());
                                        ConversationIdType conversationIdTypeC = bojhVarB.C();
                                        if (!((Boolean) avos.c.e()).booleanValue()) {
                                            cnqjVarA = new cnqj();
                                        }
                                        cpebVarD2 = cpeb.d(conversationIdTypeC, cnqjVarA);
                                    } else {
                                        cicl ciclVar2 = this.f;
                                        Optional optional20 = ((ciaj) cicrVar).l;
                                        ejwl.b(optional20.isPresent(), "Participant must not be null when getting or creating a one to one conversation.");
                                        ejwl.b(optional20.get().size() == 1, "There should only be one participant when getting or creating a one to one conversation.");
                                        ParticipantsTable.BindData bindData2 = (ParticipantsTable.BindData) optional20.get().get(0);
                                        long jLongValue4 = ((Long) ((ciaj) cicrVar).d.orElse(-1L)).longValue();
                                        new cnqj();
                                        Optional optionalEmpty4 = Optional.empty();
                                        cczi ccziVar = avow.f;
                                        if (((Boolean) ccziVar.e()).booleanValue()) {
                                            optionalEmpty4 = ((avpc) ciclVar2.h.b()).q(ejwk.b(((ParticipantsTable.BindData) optional20.get().get(0)).T()));
                                        }
                                        if (((ciaj) cicrVar).b) {
                                            ((eksl) cicl.a.n().h("com/google/android/apps/messaging/shared/rcs/conversation/RcsConversationAndThreadIdCreatorLegacy", "getOrCreateConversationIdAndThreadIdForOneToOne", 338, "RcsConversationAndThreadIdCreatorLegacy.java")).q("Get or create conversation and thread ID for 1:1 RBM bot chat.");
                                            cnqjVarB = ((chvp) ciclVar2.e.b()).g(cmpf.b(bindData2));
                                        } else {
                                            ((eksl) cicl.a.n().h("com/google/android/apps/messaging/shared/rcs/conversation/RcsConversationAndThreadIdCreatorLegacy", "getOrCreateConversationIdAndThreadIdForOneToOne", 343, "RcsConversationAndThreadIdCreatorLegacy.java")).q("Get or create conversation and thread ID for 1:1 rcs chat.");
                                            cnqjVarB = cnqj.b(ciclVar2.f.c(bindData2));
                                        }
                                        baqv baqvVarA = ((baqy) ciclVar2.b.b()).a(cnqk.a(cnqjVarB), bvdk.UNARCHIVED, bindData2, jLongValue4);
                                        if (((Boolean) ccziVar.e()).booleanValue()) {
                                            auvh.h(((awgi) ciclVar2.i.b()).a(baqvVarA.a(), baqvVarA.b(), optionalEmpty4, ekgb.r(ejwk.b(((ParticipantsTable.BindData) optional20.get().get(0)).T())), emum.RECEIVE_RCS_MESSAGE_ONE_ON_ONE_LEGACY));
                                        }
                                        ciah ciahVar = baqvVarA == null ? null : new ciah(cpeb.d(baqvVarA.a(), cnqjVarB), baqvVarA);
                                        if (ciahVar == null) {
                                            cpebVarD2 = null;
                                        } else {
                                            if (((Boolean) avow.e.e()).booleanValue()) {
                                                baqv baqvVar = ciahVar.b;
                                                auvh.h(awgh.a(baqvVar.a(), baqvVar.b(), emum.RECEIVE_RCS_MESSAGE_ONE_ON_ONE_ALTOGETHER, z2, optional, ekgbVar2, awgiVar2));
                                            }
                                            cpebVarD2 = ciahVar.a;
                                        }
                                    }
                                    eieuVar2.close();
                                    return cpebVarD2;
                                }
                                if (((ciaj) cicrVar).c && optionalEmpty2.isPresent()) {
                                    boolean z12 = true;
                                    if (((emag) ((emac) optionalEmpty2.get()).instance).k > 1) {
                                        z12 = false;
                                    }
                                    g(z12, false, optionalEmpty2);
                                }
                                if (cpebVarD != null && ((Boolean) avow.e.e()).booleanValue()) {
                                    auvh.h(awgh.a(((cpdx) cpebVarD).a, false, emum.RECEIVE_RCS_MESSAGE_ONE_ON_ONE_ALTOGETHER, z2, optional, ekgbVar2, awgiVar2));
                                }
                                cpebVarD2 = cpebVarD;
                                eieuVar2.close();
                                return cpebVarD2;
                            } catch (Throwable th6) {
                                th = th6;
                                th = th;
                                eieuVar.close();
                                throw th;
                            }
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        eieuVar = eieuVarK;
                    }
                }
            }
        } catch (Throwable th8) {
            th = th8;
            eieuVar = eieuVarK;
        }
        try {
            eieuVar.close();
            throw th;
        } catch (Throwable th9) {
            th.addSuppressed(th9);
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cicm
    public final eiju d(final cicr cicrVar) {
        return eijx.g(new Callable() { // from class: ciar
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.a(cicrVar);
            }
        }, this.e);
    }
}
