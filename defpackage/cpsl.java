package defpackage;

import android.text.TextUtils;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.data.suggestions.SuggestionData;
import com.google.android.apps.messaging.shared.datamodel.data.suggestions.impl.RbmSuggestionData;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Function$CC;
import j$.util.stream.Stream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cpsl {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/util/cloudstore/CmsMessageObjectFetcher");
    public final fcsu b;
    public final fcsu c;
    public final fcsu d;
    public final fcsu e;
    public final fcsu f;
    public final fcsu g;
    public final fcsu h;
    public final dqsn i;
    public final fcsu j;
    public final fcsu k;
    public final fcsu l;
    public final aqfg m;
    private final fcsu n;
    private final fcsu o;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cpsl(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, dqsn dqsnVar, fcsu fcsuVar10, fcsu fcsuVar11, fcsu fcsuVar12, aqfg aqfgVar) {
        this.b = fcsuVar;
        this.n = fcsuVar2;
        this.c = fcsuVar3;
        this.d = fcsuVar4;
        this.o = fcsuVar5;
        this.e = fcsuVar6;
        this.f = fcsuVar7;
        this.g = fcsuVar8;
        this.h = fcsuVar9;
        this.i = dqsnVar;
        this.j = fcsuVar10;
        this.k = fcsuVar11;
        this.l = fcsuVar12;
        this.m = aqfgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final ekgb g(cprt cprtVar) {
        int i = ekgb.d;
        ekfw ekfwVar = new ekfw();
        ParticipantsTable.BindData bindDataD = cprtVar.d();
        if (bindDataD != null) {
            cpre.a(bindDataD, ekfwVar);
        }
        ParticipantsTable.BindData bindDataE = cprtVar.e();
        if (bindDataE != null) {
            cpre.a(bindDataE, ekfwVar);
        }
        bojh bojhVarB = cprtVar.b();
        if (bojhVarB != null) {
            String strS = bojhVarB.S();
            ConversationIdType conversationIdTypeC = bojhVarB.C();
            if (TextUtils.isEmpty(strS) && !conversationIdTypeC.b()) {
                ekfwVar.h(new cpyp(conversationIdTypeC.a(), 2));
            }
        }
        return ekfwVar.g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final bojh a(ConversationIdType conversationIdType) {
        return ((bakt) this.o.b()).r(conversationIdType);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ParticipantsTable.BindData b() {
        return ((bbca) this.d.b()).a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ParticipantsTable.BindData c(String str) {
        ParticipantsTable.BindData bindDataB = ((bbca) this.d.b()).b(str);
        if (bindDataB == null) {
            return null;
        }
        return bindDataB.r() != -2 ? b() : bindDataB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final cprt d(MessageCoreData messageCoreData, ParticipantsTable.BindData bindData, bpvd bpvdVar, List list, List list2, ekgp ekgpVar, List list3, ParticipantsTable.BindData bindData2, bojh bojhVar) {
        ParticipantsTable.BindData bindData3;
        ekgb ekgbVar;
        ekgb ekgbVar2;
        ekgp ekgpVar2;
        ekgb ekgbVar3;
        if (!this.m.a()) {
            bindData3 = bindData2;
        } else if (bindData2 == null) {
            bindData3 = null;
        } else if (bindData2.r() != -2) {
            bindData3 = bindData;
        }
        cplr cplrVar = new cplr();
        int i = ekgb.d;
        ekgb ekgbVar4 = ekoe.a;
        cplrVar.b(ekgbVar4);
        cplrVar.d(ekgbVar4);
        cplrVar.c(ekgbVar4);
        cplrVar.a(ekoj.a);
        if (messageCoreData == null) {
            throw new NullPointerException("Null message");
        }
        cplrVar.a = messageCoreData;
        cplrVar.b = bindData3;
        cplrVar.c = bindData;
        cplrVar.d = bojhVar;
        cplrVar.e = bpvdVar;
        cplrVar.b(list);
        cplrVar.d(list2);
        cplrVar.c(list3);
        if (((apom) this.l.b()).a() && cpyl.a()) {
            cplrVar.a(ekgpVar);
        }
        MessageCoreData messageCoreData2 = cplrVar.a;
        if (messageCoreData2 != null && (ekgbVar = cplrVar.f) != null && (ekgbVar2 = cplrVar.g) != null && (ekgpVar2 = cplrVar.h) != null && (ekgbVar3 = cplrVar.i) != null) {
            return new cpls(messageCoreData2, cplrVar.b, cplrVar.c, cplrVar.d, cplrVar.e, ekgbVar, ekgbVar2, ekgpVar2, ekgbVar3);
        }
        StringBuilder sb = new StringBuilder();
        if (cplrVar.a == null) {
            sb.append(" message");
        }
        if (cplrVar.f == null) {
            sb.append(" conversationSuggestions");
        }
        if (cplrVar.g == null) {
            sb.append(" spamSources");
        }
        if (cplrVar.h == null) {
            sb.append(" cmsData");
        }
        if (cplrVar.i == null) {
            sb.append(" messageAnnotations");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ekgp e(MessageIdType messageIdType) {
        ekgp ekgpVarJ;
        eieu eieuVarK = eiiy.k("CmsMessageObjectFetcher#getCmsData");
        try {
            if (((apom) this.l.b()).a() && cpyl.a()) {
                fcsu fcsuVar = this.g;
                ekgpVarJ = ((Optional) fcsuVar.b()).isEmpty() ? ekoj.a : ekgp.j(((cpme) this.h.b()).b((Map) ((Optional) fcsuVar.b()).get(), messageIdType.toString()));
            }
            eieuVarK.close();
            return ekgpVarJ;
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
    public final Optional f(final MessageIdType messageIdType) {
        return Optional.ofNullable(((baxe) this.n.b()).w(messageIdType)).map(new Function() { // from class: cpsg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                cpsl cpslVar = this.a;
                fcsu fcsuVar = cpslVar.b;
                MessageCoreData messageCoreData = (MessageCoreData) obj;
                ParticipantsTable.BindData bindDataB = cpslVar.b();
                MessageIdType messageIdType2 = messageIdType;
                bpvd bpvdVar = (bpvd) bbfz.c(messageIdType2).orElse(null);
                eieu eieuVarK = eiiy.k("ConversationSuggestionDatabaseOperations#getConversationSuggestionsByMessageId");
                try {
                    cqaz.h();
                    String[] strArr = bofr.a;
                    bofq bofqVar = new bofq();
                    bofqVar.b(messageIdType2);
                    bofp bofpVar = new bofp(bofqVar);
                    cqaz.h();
                    bofm bofmVarA = bofr.a();
                    bofmVarA.A("getConversationSuggestions");
                    bofmVarA.k(bofpVar);
                    boet boetVar = (boet) bofmVarA.b().p();
                    try {
                        ArrayList arrayList = new ArrayList();
                        while (boetVar.moveToNext()) {
                            arrayList.add(crhj.a((bods) boetVar.cQ()));
                        }
                        boetVar.close();
                        eieuVarK.close();
                        Stream map = Collection.EL.stream(arrayList).map(new Function() { // from class: cpru
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj2) {
                                return ((RbmSuggestionData) ((SuggestionData) obj2)).b;
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        });
                        int i = ekgb.d;
                        List list = (List) map.collect(ekcv.a);
                        ekgb ekgbVarA = ((csea) cpslVar.f.b()).a(new cspi(messageIdType2));
                        ekgp ekgpVarE = cpslVar.e(messageIdType2);
                        ekfw ekfwVar = new ekfw();
                        ekfwVar.j(cqyx.a(messageIdType2).d);
                        return cpslVar.d(messageCoreData, bindDataB, bpvdVar, list, ekgbVarA, ekgpVarE, ekfwVar.g(), cpslVar.c(messageCoreData.aB()), cpslVar.a(messageCoreData.A()));
                    } finally {
                    }
                } finally {
                }
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
    }
}
