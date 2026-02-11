package defpackage;

import android.content.ContentValues;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.util.function.Consumer;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cgsq implements cgst {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/penpal/palmode/mapping/DatabaseBackedGcidMappingService");
    private final cgst b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cgsq(fdjx fdjxVar, cgst cgstVar, fcsu fcsuVar) {
        fdjxVar.getClass();
        fcsuVar.getClass();
        this.b = cgstVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cgst
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(final axcm axcmVar, final ConversationIdType conversationIdType, fcxy fcxyVar) {
        cgsp cgspVar;
        Object objB;
        if (fcxyVar instanceof cgsp) {
            cgspVar = (cgsp) fcxyVar;
            int i = cgspVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cgspVar.c = i - Integer.MIN_VALUE;
            } else {
                cgspVar = new cgsp(this, fcxyVar);
            }
        }
        Object obj = cgspVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cgspVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            String[] strArr = bpoa.a;
            bpnv bpnvVar = new bpnv(bpoa.a);
            bpnvVar.A("DatabaseBackedGcidMappingService#get");
            bpnvVar.c(new Function() { // from class: cgsm
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    bpnz bpnzVar = (bpnz) obj2;
                    bpnzVar.c(axcmVar);
                    return bpnzVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            bpnvVar.c(new Function() { // from class: cgsn
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    bpnz bpnzVar = (bpnz) obj2;
                    bpnzVar.b(conversationIdType);
                    return bpnzVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            bpmx bpmxVar = (bpmx) bpnvVar.b().l();
            if (bpmxVar != null) {
                String strK = bpmxVar.k();
                ekrw ekrwVarE = a.e();
                ekrwVarE.X(eksq.a, "Bugle");
                ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/penpal/palmode/mapping/DatabaseBackedGcidMappingService", "getOrCreateGeminiConversationId-0E7RQCE", 43, "DatabaseBackedGcidMappingService.kt")).t("Found gcid in the database: %s, returning", strK);
                strK.getClass();
                return new cgsr(strK);
            }
            cgst cgstVar = this.b;
            cgspVar.d = axcmVar;
            cgspVar.e = conversationIdType;
            cgspVar.c = 1;
            objB = cgstVar.b(axcmVar, conversationIdType, cgspVar);
            if (objB == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            conversationIdType = cgspVar.e;
            axcmVar = cgspVar.d;
            fctl.b(obj);
            objB = ((fctk) obj).a;
        }
        ekrw ekrwVarE2 = a.e();
        ekrwVarE2.X(eksq.a, "Bugle");
        ((ekrd) ekrwVarE2.h("com/google/android/apps/messaging/shared/penpal/palmode/mapping/DatabaseBackedGcidMappingService", "getOrCreateGeminiConversationId-0E7RQCE", 48, "DatabaseBackedGcidMappingService.kt")).t("Result from delegate: %s", new fctk(objB));
        cgsr cgsrVar = (cgsr) (true != (objB instanceof fctj) ? objB : null);
        if (cgsrVar != null) {
            String[] strArr2 = bpoa.a;
            bpna bpnaVar = new bpna();
            bpnaVar.d(axcmVar);
            bpnaVar.b(conversationIdType);
            bpnaVar.c((String) cgsrVar.b);
            final bpmx bpmxVarA = bpnaVar.a();
            final bpny bpnyVar = new bpny((bpnz) new Function() { // from class: cgso
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    bpnz bpnzVar = (bpnz) obj2;
                    bpnzVar.c(axcmVar);
                    bpnzVar.b(conversationIdType);
                    return bpnzVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }.apply(new bpnz()));
            final dqsy dqsyVarA = bpoa.a();
            ((Boolean) dqsyVarA.o(new ejxr() { // from class: bpmu
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejxr
                public final Object get() {
                    String[] strArr3 = bpoa.a;
                    bpnx bpnxVar = new bpnx();
                    ContentValues contentValues = bpnxVar.a;
                    bpmx bpmxVar2 = bpmxVarA;
                    dqru.v(contentValues, "gemini_conversation_id", bpmxVar2.k());
                    bpnxVar.al();
                    bpnxVar.af(bpnyVar);
                    bpnxVar.an(new dqsb("gemini_conversation_id_mappings", "-updateOrInsert-update"));
                    if (bpnxVar.a().e() != 0) {
                        return true;
                    }
                    final dqsy dqsyVar = dqsyVarA;
                    return Boolean.valueOf(dqru.b(bpoa.a(), "gemini_conversation_id_mappings", bpmxVar2, new Function() { // from class: bpms
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj2) {
                            return Long.valueOf(dqsyVar.O("gemini_conversation_id_mappings", (dqst) obj2));
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }, new Consumer() { // from class: bpmt
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Consumer
                        /* renamed from: accept */
                        public final void z(Object obj2) {
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    }) != -1);
                }
            })).booleanValue();
        }
        return objB;
    }
}
