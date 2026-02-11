package defpackage;

import android.database.MatrixCursor;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.apps.messaging.shared.datamodel.data.MessageData;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.data.message.part.MessagePartCoreData;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.PartsTable;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Collection;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Stream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.function.Function;
import java.util.function.Predicate;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bzzd implements bzwr {
    public static final cqce a = cqce.g("BugleCms", "CmsMessageBugleMergeHandlerImpl");
    public static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/mergehandlers/CmsMessageBugleMergeHandlerImpl");
    public static final brao[] c;
    public static final brao[] d;
    public final Optional e;
    private final fcsu f;
    private final eosc g;
    private final cajh h;
    private final Optional i;
    private final efwo j;
    private final apom k;
    private final apoi l;
    private final apoj m;
    private final appz n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        bran branVar = MessagesTable.c;
        brao braoVar = branVar.a;
        brao braoVar2 = branVar.M;
        brao braoVar3 = branVar.j;
        brao braoVar4 = branVar.n;
        brao braoVar5 = branVar.m;
        brao braoVar6 = branVar.k;
        brao braoVar7 = branVar.B;
        brao braoVar8 = branVar.D;
        brao braoVar9 = branVar.L;
        brao braoVar10 = branVar.N;
        brao braoVar11 = branVar.X;
        brao braoVar12 = branVar.G;
        brao braoVar13 = branVar.C;
        brao braoVar14 = branVar.af;
        brao braoVar15 = branVar.b;
        brao braoVar16 = branVar.i;
        c = new brao[]{braoVar, braoVar2, braoVar3, braoVar4, braoVar5, braoVar6, braoVar7, braoVar8, braoVar9, braoVar10, braoVar11, braoVar10, braoVar12, braoVar13, braoVar14, braoVar15, braoVar16};
        d = new brao[]{braoVar, braoVar2, braoVar3, braoVar4, braoVar5, braoVar6, braoVar7, braoVar8, braoVar9, braoVar10, braoVar11, braoVar10, braoVar12, braoVar13, braoVar14, braoVar15, braoVar16, branVar.ar};
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bzzd(fcsu fcsuVar, eosc eoscVar, cajh cajhVar, Optional optional, Optional optional2, efwo efwoVar, apom apomVar, apoi apoiVar, apoj apojVar, appz appzVar) {
        this.f = fcsuVar;
        this.g = eoscVar;
        this.h = cajhVar;
        this.i = optional;
        this.e = optional2;
        this.j = efwoVar;
        this.k = apomVar;
        this.l = apoiVar;
        this.m = apojVar;
        this.n = appzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v2, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    public static ekgp d(Map map) {
        ArrayList arrayList = new ArrayList();
        HashMap map2 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            MessagesTable.BindData bindData = (MessagesTable.BindData) entry.getValue();
            String strW = bindData.W();
            if (TextUtils.isEmpty(strW)) {
                ekrw ekrwVarJ = b.j();
                ekrwVarJ.X(eksq.a, "BugleCms");
                ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/mergehandlers/CmsMessageBugleMergeHandlerImpl", "findDuplicateForMmsPushNotification", 1860, "CmsMessageBugleMergeHandlerImpl.java")).t("Restoring a MMS_PUSH_NOTIFICATION with no mms_content_location. cms_id = %s", entry.getKey());
            } else {
                String[] strArr = MessagesTable.a;
                brec brecVar = new brec();
                brecVar.m(bindData.D());
                brecVar.ap(new dqpj("messages.mms_content_location", 1, String.valueOf(strW)));
                arrayList.add(brecVar);
                map2.put(strW, (String) entry.getKey());
            }
        }
        if (arrayList.isEmpty()) {
            ekrw ekrwVarJ2 = b.j();
            ekrwVarJ2.X(eksq.a, "BugleCms");
            ((ekrd) ((ekrd) ekrwVarJ2).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/mergehandlers/CmsMessageBugleMergeHandlerImpl", "findDuplicateForMmsPushNotification", 1876, "CmsMessageBugleMergeHandlerImpl.java")).r("There is no CMS messages to dedup, requested size = %s", map.size());
            return ekoj.a;
        }
        String[] strArr2 = MessagesTable.a;
        brec brecVar2 = new brec();
        brecVar2.j(cpyi.w);
        brecVar2.aq((brec[]) arrayList.toArray(new brec[0]));
        ArrayList arrayList2 = new ArrayList(Arrays.asList(((Boolean) ((cczi) cpyl.V.get()).e()).booleanValue() ? d : c));
        arrayList2.add(MessagesTable.c.t);
        brdr brdrVarD = MessagesTable.d();
        brdrVarD.A("findDuplicateForMmsPushNotification");
        brdrVarD.c((brao[]) arrayList2.toArray(new brao[0]));
        brdrVarD.k(new brdv(brecVar2));
        ekgb ekgbVarZ = brdrVarD.b().z();
        ekgi ekgiVar = new ekgi();
        int size = ekgbVarZ.size();
        for (int i = 0; i < size; i++) {
            MessagesTable.BindData bindData2 = (MessagesTable.BindData) ekgbVarZ.get(i);
            String str = (String) map2.get(bindData2.W());
            str.getClass();
            ekgiVar.i(str, bindData2);
        }
        return ekgiVar.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v5, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    public static Optional e(ekgb ekgbVar) {
        Stream streamFilter = Collection.EL.stream(ekgbVar).filter(new Predicate() { // from class: bzxm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Predicate and(Predicate predicate) {
                return Predicate$CC.$default$and(this, predicate);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Predicate
            /* renamed from: negate */
            public final /* synthetic */ Predicate mo538negate() {
                return Predicate$CC.$default$negate(this);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Predicate or(Predicate predicate) {
                return Predicate$CC.$default$or(this, predicate);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                cqce cqceVar = bzzd.a;
                return !TextUtils.isEmpty(((PartsTable.BindData) obj).L());
            }
        });
        int i = ekgb.d;
        ekgb ekgbVar2 = (ekgb) streamFilter.collect(ekcv.a);
        return ekgbVar2.isEmpty() ? Optional.empty() : Optional.of((PartsTable.BindData) ekgbVar2.get(0));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String f(MessagesTable.BindData bindData) {
        return bindData.D().a + "_" + bindData.w();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String g(MessagesTable.BindData bindData) {
        return bindData.D().a + "_" + ((bindData.w() / 1000) * 1000);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String h(MessagesTable.BindData bindData) {
        return bindData.w() + "_" + bindData.D().a + "_" + bindData.s();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Function i(final MessagesTable.BindData bindData) {
        return bindData.m() != 0 ? new Function() { // from class: bzyb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                brec brecVar = (brec) obj;
                cqce cqceVar = bzzd.a;
                final MessagesTable.BindData bindData2 = bindData;
                brecVar.b(new Function() { // from class: bzxz
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        brec brecVar2 = (brec) obj2;
                        cqce cqceVar2 = bzzd.a;
                        brecVar2.P((bindData2.w() / 1000) * 1000);
                        return brecVar2;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }, new Function() { // from class: bzyk
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        brec brecVar2 = (brec) obj2;
                        cqce cqceVar2 = bzzd.a;
                        brecVar2.P(bindData2.w());
                        return brecVar2;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                return brecVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        } : new Function() { // from class: bzya
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                brec brecVar = (brec) obj;
                cqce cqceVar = bzzd.a;
                brecVar.P(bindData.w());
                return brecVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        };
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int l(boolean z) {
        return z ? 1 : 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean m(MessagesTable.BindData bindData, MessagesTable.BindData bindData2) {
        return !((Boolean) ((cczi) cpyl.V.get()).e()).booleanValue() ? Objects.equals(bindData.U(), bindData2.U()) && bindData.m() == bindData2.m() && bindData.ai() == bindData2.ai() && bindData.ah() == bindData2.ah() && bindData.s() == bindData2.s() && Objects.equals(bindData.S(), bindData2.S()) && bindData.o() == bindData2.o() && Objects.equals(bindData.V(), bindData2.V()) && bindData.t() == bindData2.t() && Objects.equals(bindData.T(), bindData2.T()) && bindData.ag() == bindData2.ag() && Objects.equals(bindData.I(), bindData2.I()) && bindData.P() == cpyi.MERGED_FROM_CMS : Objects.equals(bindData.U(), bindData2.U()) && bindData.m() == bindData2.m() && bindData.ai() == bindData2.ai() && bindData.ah() == bindData2.ah() && bindData.s() == bindData2.s() && Objects.equals(bindData.S(), bindData2.S()) && bindData.o() == bindData2.o() && Objects.equals(bindData.V(), bindData2.V()) && bindData.t() == bindData2.t() && Objects.equals(bindData.T(), bindData2.T()) && bindData.ag() == bindData2.ag() && Objects.equals(bindData.I(), bindData2.I()) && bindData.P() == cpyi.MERGED_FROM_CMS && bindData.R().equals(bindData2.R());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bzwr
    public final eiju a(final MessagesTable.BindData bindData, final MessagesTable.BindData bindData2, final ekgb ekgbVar, final epjf epjfVar) {
        return eijx.f(new Runnable() { // from class: bzxx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.a.k(bindData, bindData2, ekgbVar, epjfVar, false);
            }
        }, this.g).f(bzyy.class, new eooz() { // from class: bzxy
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                cqce cqceVar = bzzd.a;
                return eijx.d((bzyy) obj);
            }
        }, eoqg.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bzwr
    public final ekgp b(Map map) {
        if (((Boolean) ((cczi) cpyl.V.get()).e()).booleanValue()) {
            final ekgp ekgpVar = (ekgp) Collection.EL.stream(map.values()).filter(new Predicate() { // from class: bzyh
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Predicate and(Predicate predicate) {
                    return Predicate$CC.$default$and(this, predicate);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Predicate
                /* renamed from: negate */
                public final /* synthetic */ Predicate mo538negate() {
                    return Predicate$CC.$default$negate(this);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Predicate or(Predicate predicate) {
                    return Predicate$CC.$default$or(this, predicate);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    MessagesTable.BindData bindData = (MessagesTable.BindData) obj;
                    cqce cqceVar = bzzd.a;
                    return bindData.R() != null && bindData.R().isPresent();
                }
            }).collect(ekcv.a(new Function() { // from class: bzyi
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return ((MessagesTable.BindData) obj).R();
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }, new Function() { // from class: bzyj
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    MessagesTable.BindData bindData = (MessagesTable.BindData) obj;
                    cqce cqceVar = bzzd.a;
                    return bindData;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }));
            if (!ekgpVar.isEmpty()) {
                eieu eieuVarK = eiiy.k("CmsMessageMergeHandler#findDuplicateByMessagePersistenceIds");
                try {
                    brdr brdrVarD = MessagesTable.d();
                    brdrVarD.A("findDuplicateByMessagePersistenceIds");
                    brdrVarD.h(new Function() { // from class: bzyl
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            brec brecVar = (brec) obj;
                            cqce cqceVar = bzzd.a;
                            ekhx ekhxVarKeySet = ekgpVar.keySet();
                            int iIntValue = MessagesTable.g().intValue();
                            if (iIntValue < 60370) {
                                dqru.x("message_persistence_id", iIntValue);
                            }
                            ekfw ekfwVar = new ekfw();
                            Iterator<E> it = ekhxVarKeySet.iterator();
                            while (it.hasNext()) {
                                ekfwVar.h(String.valueOf(basg.b((Optional) it.next())));
                            }
                            brecVar.ap(new dqpm("messages.message_persistence_id", 3, brec.as(ekfwVar.g()), false));
                            return brecVar;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                    brdrVarD.c(d);
                    ekgp ekgpVar2 = (ekgp) Collection.EL.stream(((ekgp) Collection.EL.stream(brdrVarD.b().z()).collect(ekcv.a(new Function() { // from class: bzym
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            cqce cqceVar = bzzd.a;
                            return ((UUID) ((MessagesTable.BindData) obj).R().get()).toString();
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }, new Function() { // from class: bzyn
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            MessagesTable.BindData bindData = (MessagesTable.BindData) obj;
                            cqce cqceVar = bzzd.a;
                            return bindData;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }))).entrySet()).filter(new Predicate() { // from class: bzyo
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Predicate and(Predicate predicate) {
                            return Predicate$CC.$default$and(this, predicate);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Predicate
                        /* renamed from: negate */
                        public final /* synthetic */ Predicate mo538negate() {
                            return Predicate$CC.$default$negate(this);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Predicate or(Predicate predicate) {
                            return Predicate$CC.$default$or(this, predicate);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            cqce cqceVar = bzzd.a;
                            return ekgpVar.get(Optional.of(UUID.fromString((String) ((Map.Entry) obj).getKey()))) != null;
                        }
                    }).collect(ekcv.a(new Function() { // from class: bzyp
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            cqce cqceVar = bzzd.a;
                            MessagesTable.BindData bindData = (MessagesTable.BindData) ekgpVar.get(Optional.of(UUID.fromString((String) ((Map.Entry) obj).getKey())));
                            bindData.getClass();
                            bindData.U().getClass();
                            return bindData.U();
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }, new Function() { // from class: bzyq
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            return (MessagesTable.BindData) ((Map.Entry) obj).getValue();
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }));
                    eieuVarK.close();
                    return ekgpVar2;
                } catch (Throwable th) {
                    try {
                        eieuVarK.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        }
        return ekoj.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bzwr
    public final ekgp c(Map map) {
        final Set setKeySet = map.keySet();
        if (setKeySet.isEmpty()) {
            return ekoj.a;
        }
        eieu eieuVarK = eiiy.k("CmsMessageMergeHandler#findDupByCmsIds");
        try {
            brdr brdrVarD = MessagesTable.d();
            brdrVarD.A("findDuplicationByCmsIds");
            brdrVarD.h(new Function() { // from class: bzwx
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    brec brecVar = (brec) obj;
                    cqce cqceVar = bzzd.a;
                    brecVar.g(setKeySet);
                    return brecVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            brdrVarD.c(d);
            ekgp ekgpVar = (ekgp) Collection.EL.stream(brdrVarD.b().z()).filter(new Predicate() { // from class: bzwy
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Predicate and(Predicate predicate) {
                    return Predicate$CC.$default$and(this, predicate);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Predicate
                /* renamed from: negate */
                public final /* synthetic */ Predicate mo538negate() {
                    return Predicate$CC.$default$negate(this);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Predicate or(Predicate predicate) {
                    return Predicate$CC.$default$or(this, predicate);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    cqce cqceVar = bzzd.a;
                    return ((MessagesTable.BindData) obj).U() != null;
                }
            }).collect(ekcv.a(new Function() { // from class: bzwz
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    cqce cqceVar = bzzd.a;
                    return ejwk.b(((MessagesTable.BindData) obj).U());
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }, new Function() { // from class: bzxa
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    MessagesTable.BindData bindData = (MessagesTable.BindData) obj;
                    cqce cqceVar = bzzd.a;
                    return bindData;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }));
            eieuVarK.close();
            return ekgpVar;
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
    public final void j(MatrixCursor matrixCursor, bzzn bzznVar) {
        MessagesTable.BindData bindDataA = bzznVar.a();
        MessagesTable.BindData bindDataB = bzznVar.b();
        MessageIdType messageIdTypeE = bindDataA.E();
        if (bindDataB.m() == 2 && bindDataA.m() == 1) {
            bquu bquuVarJ = bindDataB.J();
            bquuVarJ.P(bindDataA.m());
            bquuVarJ.Z(bindDataA.ai());
            bquuVarJ.aq(bindDataA.s());
            bindDataB = bquuVarJ.a();
        }
        if (this.n.a() && bindDataA.ai()) {
            bquu bquuVarJ2 = bindDataB.J();
            bquuVarJ2.Z(bindDataA.ai());
            bindDataB = bquuVarJ2.a();
        }
        if (m(bindDataA, bindDataB)) {
            ekrw ekrwVarH = b.h();
            ekrwVarH.X(eksq.a, "BugleCms");
            ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/mergehandlers/CmsMessageBugleMergeHandlerImpl", "addRowToOverwriteMatrix", 842, "CmsMessageBugleMergeHandlerImpl.java")).D("Skip batched update (new) of identical message bugleDbId=%s cmsId=%s", bindDataA.E().b(), bindDataB.U());
        } else {
            String str = !TextUtils.isEmpty(basd.d(bindDataB.I())) ? bindDataB.I().b : !TextUtils.isEmpty(basd.d(bindDataA.I())) ? bindDataA.I().b : null;
            if (((Boolean) ((cczi) cpyl.V.get()).e()).booleanValue()) {
                matrixCursor.addRow(new Object[]{Long.valueOf(messageIdTypeE.a), bindDataB.U(), Integer.valueOf(bindDataB.m()), Integer.valueOf(l(bindDataB.ah())), Integer.valueOf(bindDataB.s()), Integer.valueOf(l(bindDataB.ai())), bindDataB.S(), Integer.valueOf(bindDataB.o()), bindDataB.V(), Long.valueOf(bindDataB.t()), bindDataB.T(), Integer.valueOf(l(bindDataB.ag())), str, bindDataB.P(), ((UUID) bindDataB.R().get()).toString()});
            } else {
                matrixCursor.addRow(new Object[]{Long.valueOf(messageIdTypeE.a), bindDataB.U(), Integer.valueOf(bindDataB.m()), Integer.valueOf(l(bindDataB.ah())), Integer.valueOf(bindDataB.s()), Integer.valueOf(l(bindDataB.ai())), bindDataB.S(), Integer.valueOf(bindDataB.o()), bindDataB.V(), Long.valueOf(bindDataB.t()), bindDataB.T(), Integer.valueOf(l(bindDataB.ag())), str, bindDataB.P()});
            }
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[MOVE]}, finally: {[MOVE, THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Incorrect finally slice size: {[MOVE, INVOKE] complete}, expected: {[MOVE, THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Multi-variable search result rejected for r4v38, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r6v5, resolved type: E */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02c8 A[Catch: all -> 0x0603, TRY_ENTER, TryCatch #1 {all -> 0x0603, blocks: (B:83:0x02a3, B:89:0x02c8, B:91:0x02d7, B:92:0x02df, B:94:0x02e5), top: B:215:0x02a3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(MessagesTable.BindData bindData, MessagesTable.BindData bindData2, ekgb ekgbVar, epjf epjfVar, boolean z) throws Throwable {
        MessagesTable.BindData bindDataA;
        String str;
        String str2;
        int i;
        MessagesTable.BindData bindData3;
        String str3;
        String str4;
        Object obj;
        String str5;
        String str6;
        int i2;
        int i3;
        ekgb ekgbVar2;
        eieu eieuVar;
        Throwable th;
        eieu eieuVarK;
        final bzzd bzzdVar;
        MessageCoreData messageCoreDataW;
        String str7;
        int i4;
        int i5;
        final MessageCoreData messageCoreData;
        MessageIdType messageIdType;
        eieu eieuVar2;
        String str8;
        brdu brduVar;
        MessageIdType messageIdTypeE = bindData.E();
        if (bindData2.m() == 2 && bindData.m() == 1) {
            bquu bquuVarJ = bindData2.J();
            bquuVarJ.P(bindData.m());
            bquuVarJ.Z(bindData.ai());
            bquuVarJ.aq(bindData.s());
            bindDataA = bquuVarJ.a();
        } else {
            bindDataA = bindData2;
        }
        if (this.n.a() && bindData.ai() && !bindDataA.ai()) {
            bquu bquuVarJ2 = bindDataA.J();
            bquuVarJ2.Z(true);
            bindDataA = bquuVarJ2.a();
        }
        MessagesTable.BindData bindData4 = bindDataA;
        if (m(bindData, bindData4)) {
            ekrw ekrwVarH = b.h();
            ekrwVarH.X(eksq.a, "BugleCms");
            ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/mergehandlers/CmsMessageBugleMergeHandlerImpl", "overwriteWithCmsMessage", 928, "CmsMessageBugleMergeHandlerImpl.java")).D("Skip update of identical message bugleDbId=%s cmsId=%s.", bindData.E().b(), bindData4.U());
            return;
        }
        if (z) {
            str = "CmsMessageBugleMergeHandlerImpl#overwriteMessageWithCmsMessage";
            str2 = "overwriteWithCmsMessage";
            i = 1;
            bindData3 = bindData4;
            str3 = "CmsMessageBugleMergeHandlerImpl.java";
            str4 = "com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/mergehandlers/CmsMessageBugleMergeHandlerImpl";
            obj = "BugleCms";
            str5 = "Message Bugle update failed, message id = %s. cms_id = %s";
            str6 = "Bugle message id";
            i2 = 0;
        } else {
            eieu eieuVarK2 = eiiy.k("CmsMessageBugleMergeHandlerImpl#overwriteMessageWithCmsMessage");
            i2 = 0;
            try {
                String strU = bindData4.U();
                i = 1;
                int iM = bindData4.m();
                int iS = bindData4.s();
                boolean zAi = bindData4.ai();
                str = "CmsMessageBugleMergeHandlerImpl#overwriteMessageWithCmsMessage";
                boolean zAh = bindData4.ah();
                eieuVar2 = eieuVarK2;
                try {
                    int iO = bindData4.o();
                    bindData3 = bindData4;
                    String strS = bindData3.S();
                    String strV = bindData3.V();
                    str3 = "CmsMessageBugleMergeHandlerImpl.java";
                    str4 = "com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/mergehandlers/CmsMessageBugleMergeHandlerImpl";
                    long jT = bindData3.t();
                    str2 = "overwriteWithCmsMessage";
                    String strT = bindData3.T();
                    obj = "BugleCms";
                    boolean zAg = bindData3.ag();
                    Optional optionalR = bindData3.R();
                    if (((Boolean) ((cczi) cpyl.V.get()).e()).booleanValue()) {
                        String[] strArr = MessagesTable.a;
                        str8 = "Bugle message id";
                        brduVar = new brdu();
                        brduVar.ap("overwriteMessageWithCmsMessage");
                        brduVar.al();
                        brduVar.k(strU);
                        brduVar.z(iM);
                        brduVar.F(zAi);
                        brduVar.v(zAh);
                        brduVar.U(iS);
                        brduVar.i(strS);
                        brduVar.C(iO);
                        brduVar.o(strV);
                        brduVar.l(jT);
                        brduVar.j(strT);
                        brduVar.q(zAg);
                        int iIntValue = MessagesTable.g().intValue();
                        int iIntValue2 = MessagesTable.g().intValue();
                        if (iIntValue2 < 60370) {
                            dqru.x("message_persistence_id", iIntValue2);
                        }
                        if (iIntValue >= 60370) {
                            if (optionalR == null || optionalR.equals(basg.a)) {
                                brduVar.a.putNull("message_persistence_id");
                            } else {
                                brduVar.a.put("message_persistence_id", basg.b(optionalR));
                            }
                        }
                    } else {
                        str8 = "Bugle message id";
                        String[] strArr2 = MessagesTable.a;
                        brduVar = new brdu();
                        brduVar.ap("overwriteMessageWithCmsMessage");
                        brduVar.al();
                        brduVar.k(strU);
                        brduVar.z(iM);
                        brduVar.F(zAi);
                        brduVar.v(zAh);
                        brduVar.U(iS);
                        brduVar.i(strS);
                        brduVar.C(iO);
                        brduVar.o(strV);
                        brduVar.l(jT);
                        brduVar.j(strT);
                        brduVar.q(zAg);
                    }
                    if (basd.d(bindData3.I()) != null) {
                        brduVar.E(bindData3.I());
                    }
                    brduVar.m(cpyi.CMS_RESTORE_IN_PROGRESS);
                    if (!brduVar.e(messageIdTypeE)) {
                        String str9 = str8;
                        cqbd cqbdVarE = a.e();
                        cqbdVarE.I("Failed to merge message in Bugle db");
                        cqbdVarE.A(str9, messageIdTypeE);
                        cqbdVarE.r();
                        throw new bzzb(String.format("Message Bugle update failed, message id = %s. cms_id = %s", messageIdTypeE, bindData3.U()));
                    }
                    cqbd cqbdVarC = a.c();
                    cqbdVarC.I("Successfully merged message in Bugle db");
                    str6 = str8;
                    cqbdVarC.A(str6, messageIdTypeE);
                    cqbdVarC.r();
                    eieuVar2.close();
                    str5 = "Message Bugle update failed, message id = %s. cms_id = %s";
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    try {
                        eieuVar2.close();
                        throw th3;
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                        throw th3;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                eieuVar2 = eieuVarK2;
            }
        }
        if (bindData.s() == 0 || bindData3.s() == 0) {
            i3 = i2;
            ekgbVar2 = ekgbVar;
            String str10 = str3;
            String str11 = str4;
            Object obj2 = obj;
            String strU2 = bindData3.U();
            eieu eieuVarK3 = eiiy.k(str);
            try {
                eieuVarK = eiiy.k("CmsMessageBugleMergeHandlerImpl#readMessageAndParts");
                bzzdVar = this;
                try {
                    try {
                        messageCoreDataW = ((baxe) bzzdVar.f.b()).w(messageIdTypeE);
                        try {
                            eieuVarK.close();
                            if (messageCoreDataW != null) {
                                try {
                                    cqbd cqbdVarE2 = a.e();
                                    cqbdVarE2.I("Message data not found in BugleDB during merging");
                                    cqbdVarE2.A(str6, messageIdTypeE);
                                    cqbdVarE2.r();
                                    eieuVarK3.close();
                                    str7 = str6;
                                    i4 = i3;
                                    i5 = i4;
                                } catch (Throwable th6) {
                                    th = th6;
                                    eieuVar = eieuVarK3;
                                    try {
                                        eieuVar.close();
                                        throw th;
                                    } catch (Throwable th7) {
                                        th.addSuppressed(th7);
                                        throw th;
                                    }
                                }
                            } else {
                                ArrayList arrayList = ((MessageData) messageCoreDataW).i;
                                if (arrayList.size() != ekgbVar2.size()) {
                                    String str12 = str6;
                                    cqbd cqbdVarE3 = a.e();
                                    cqbdVarE3.I("Different number of parts detected during merge. The duplication detection gives wrong decision or data is corrupted");
                                    cqbdVarE3.A(str12, messageIdTypeE);
                                    cqbdVarE3.r();
                                    throw new bzyy(messageIdTypeE);
                                }
                                Iterator it = arrayList.iterator();
                                ekqh it2 = ekgbVar2.iterator();
                                while (it.hasNext()) {
                                    MessagePartCoreData messagePartCoreData = (MessagePartCoreData) it.next();
                                    PartsTable.BindData bindData5 = (PartsTable.BindData) it2.next();
                                    String strW = messagePartCoreData.W();
                                    eieu eieuVarK4 = eiiy.k("CmsMessageBugleMergeHandlerImpl#overwritePartWithCmsPart");
                                    try {
                                        String strG = bindData5.G();
                                        ekqh ekqhVar = it2;
                                        int iO2 = bindData5.o();
                                        String str13 = strU2;
                                        int iN = bindData5.n();
                                        double dM = bindData5.m();
                                        double dK = bindData5.k();
                                        long jS = bindData5.s();
                                        MessageCoreData messageCoreData2 = messageCoreDataW;
                                        Iterator it3 = it;
                                        long jR = bindData5.r();
                                        eieuVar = eieuVarK3;
                                        try {
                                            byte[] bArrQ = bindData5.Q();
                                            String[] strArr3 = PartsTable.a;
                                            String str14 = str6;
                                            bsjh bsjhVar = new bsjh();
                                            String str15 = str5;
                                            bsjhVar.ap("overwritePartWithCmsPart");
                                            bsjhVar.al();
                                            bsjhVar.B(iO2);
                                            bsjhVar.p(iN);
                                            int iIntValue3 = PartsTable.e().intValue();
                                            int iIntValue4 = PartsTable.e().intValue();
                                            MessageIdType messageIdType2 = messageIdTypeE;
                                            if (iIntValue4 < 10005) {
                                                dqru.x("longitude", iIntValue4);
                                            }
                                            if (iIntValue3 >= 10005) {
                                                bsjhVar.a.put("longitude", Double.valueOf(dM));
                                            }
                                            int iIntValue5 = PartsTable.e().intValue();
                                            int iIntValue6 = PartsTable.e().intValue();
                                            if (iIntValue6 < 10005) {
                                                dqru.x("latitude", iIntValue6);
                                            }
                                            if (iIntValue5 >= 10005) {
                                                bsjhVar.a.put("latitude", Double.valueOf(dK));
                                            }
                                            bsjhVar.y(jS);
                                            bsjhVar.l(jR);
                                            bsjhVar.i(bArrQ);
                                            if (!TextUtils.isEmpty(strG)) {
                                                bsjhVar.h(strG);
                                            }
                                            String strF = bindData5.F();
                                            if (!TextUtils.isEmpty(strF)) {
                                                bsjhVar.g(strF);
                                            }
                                            boolean zC = bsjhVar.c(strW);
                                            eieuVarK4.close();
                                            if (!zC) {
                                                ekrw ekrwVarJ = b.j();
                                                ekrwVarJ.X(eksq.a, obj2);
                                                ((ekrd) ((ekrd) ekrwVarJ).h(str11, "overwritePartListWithCmsPartList", 1242, str10)).t("Failed to merge with Bugle partId =  %s", strW);
                                                throw new bzza(String.format(str15, messageIdType2, str13));
                                            }
                                            if (le.p(messagePartCoreData.R())) {
                                                String strG2 = bindData5.G();
                                                String strF2 = bindData5.F();
                                                Uri uriT = messagePartCoreData.t();
                                                bzzdVar.e.isPresent();
                                                if (!TextUtils.isEmpty(strG2) || !TextUtils.isEmpty(strF2) || uriT == null) {
                                                    messageCoreData = messageCoreData2;
                                                    messageIdType = messageIdType2;
                                                    Optional optional = bzzdVar.i;
                                                    if (optional.isPresent() && ((!TextUtils.isEmpty(strG2) || !TextUtils.isEmpty(strF2)) && uriT == null)) {
                                                        if (bzzdVar.l.a()) {
                                                            ekrw ekrwVarH2 = b.h();
                                                            ekrwVarH2.X(eksq.a, obj2);
                                                            ((ekrd) ((ekrd) ekrwVarH2).h(str11, "overwritePartListWithCmsPartList", 1287, str10)).D("Message ID = %s, dupPartId = %s for deduped message is a media message. Delaying media download until initial sync completes.", messageIdType, strW);
                                                        } else {
                                                            ekrw ekrwVarH3 = b.h();
                                                            ekrwVarH3.X(eksq.a, obj2);
                                                            ((ekrd) ((ekrd) ekrwVarH3).h(str11, "overwritePartListWithCmsPartList", 1295, str10)).D("Downloading media for message id = %s, dupPartId = %s for deduped message", messageIdType, strW);
                                                            messageIdTypeE = messageIdType;
                                                            ((bzqk) optional.get()).b(messageIdTypeE, str13, String.valueOf(strW), bzzdVar.j.a(), true);
                                                            i3 = 0;
                                                            messageCoreDataW = messageCoreData;
                                                            strU2 = str13;
                                                            it = it3;
                                                            eieuVarK3 = eieuVar;
                                                            str6 = str14;
                                                            str5 = str15;
                                                            it2 = ekqhVar;
                                                        }
                                                    }
                                                } else if (bzzdVar.m.a()) {
                                                    ekrw ekrwVarH4 = b.h();
                                                    ekrwVarH4.X(eksq.a, obj2);
                                                    ((ekrd) ((ekrd) ekrwVarH4).h(str11, "overwritePartListWithCmsPartList", 1257, str10)).D("Message ID = %s, dupPartId = %s for deduped message is a media message. Delaying media upload until initial sync completes.", messageIdType2, strW);
                                                    it2 = ekqhVar;
                                                    messageIdTypeE = messageIdType2;
                                                    strU2 = str13;
                                                    messageCoreDataW = messageCoreData2;
                                                    it = it3;
                                                    eieuVarK3 = eieuVar;
                                                    str6 = str14;
                                                    str5 = str15;
                                                } else {
                                                    messageIdType = messageIdType2;
                                                    ekrw ekrwVarH5 = b.h();
                                                    ekrwVarH5.X(eksq.a, obj2);
                                                    ((ekrd) ((ekrd) ekrwVarH5).h(str11, "overwritePartListWithCmsPartList", 1265, str10)).D("Uploading media for message id = %s, dupPartId = %s for deduped message", messageIdType, strW);
                                                    messageCoreData = messageCoreData2;
                                                    auvh.h(eijx.f(new Runnable() { // from class: bzxf
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        /* JADX WARN: Type inference failed for: r0v2, types: [bzrq, java.lang.Object] */
                                                        /* JADX WARN: Type inference failed for: r1v0, types: [bzrq, java.lang.Object] */
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            Optional optional2 = this.a.e;
                                                            ?? r1 = optional2.get();
                                                            MessageCoreData messageCoreData3 = messageCoreData;
                                                            evvp evvpVar = evxc.c;
                                                            r1.g(messageCoreData3, true, evvpVar);
                                                            optional2.get().f(messageCoreData3, true, evvpVar);
                                                        }
                                                    }, bzzdVar.g));
                                                }
                                                it2 = ekqhVar;
                                                messageIdTypeE = messageIdType;
                                                messageCoreDataW = messageCoreData;
                                                strU2 = str13;
                                                it = it3;
                                                eieuVarK3 = eieuVar;
                                                str6 = str14;
                                                str5 = str15;
                                            } else {
                                                it2 = ekqhVar;
                                                strU2 = str13;
                                                messageCoreDataW = messageCoreData2;
                                                it = it3;
                                                eieuVarK3 = eieuVar;
                                                str6 = str14;
                                                str5 = str15;
                                                messageIdTypeE = messageIdType2;
                                            }
                                            i3 = 0;
                                        } catch (Throwable th8) {
                                            th = th8;
                                            Throwable th9 = th;
                                            try {
                                                eieuVarK4.close();
                                                throw th9;
                                            } catch (Throwable th10) {
                                                th9.addSuppressed(th10);
                                                throw th9;
                                            }
                                        }
                                    } catch (Throwable th11) {
                                        th = th11;
                                        eieuVar = eieuVarK3;
                                    }
                                }
                                str7 = str6;
                                i4 = i3;
                                eieuVarK3.close();
                                i5 = 1;
                            }
                        } catch (Throwable th12) {
                            th = th12;
                            eieuVar = eieuVarK3;
                            th = th;
                            eieuVar.close();
                            throw th;
                        }
                    } catch (Throwable th13) {
                        eieuVar = eieuVarK3;
                        try {
                            eieuVarK.close();
                            throw th13;
                        } catch (Throwable th14) {
                            th13.addSuppressed(th14);
                            throw th13;
                        }
                    }
                } catch (Throwable th15) {
                    th = th15;
                    th = th;
                    eieuVar.close();
                    throw th;
                }
            } catch (Throwable th16) {
                th = th16;
            }
        } else {
            if (byed.g(bindData.s()) || bindData3.m() == 2) {
                i3 = i2;
            } else {
                if (ekgbVar.size() == i) {
                    i3 = i2;
                    ekgbVar2 = ekgbVar;
                    if (ekgbVar2.get(i3) == 0 || ((PartsTable.BindData) ekgbVar2.get(i3)).L() == null) {
                    }
                    i5 = 1;
                }
                String str102 = str3;
                String str112 = str4;
                Object obj22 = obj;
                String strU22 = bindData3.U();
                eieu eieuVarK32 = eiiy.k(str);
                eieuVarK = eiiy.k("CmsMessageBugleMergeHandlerImpl#readMessageAndParts");
                bzzdVar = this;
                messageCoreDataW = ((baxe) bzzdVar.f.b()).w(messageIdTypeE);
                eieuVarK.close();
                if (messageCoreDataW != null) {
                }
            }
            ekrw ekrwVarE = b.e();
            ekrwVarE.X(eksq.a, obj);
            ((ekrd) ((ekrd) ekrwVarE).h(str4, str2, 943, str3)).D("Skip updating any parts of message bugleDbId=%s cmsId=%s", bindData.E().b(), bindData3.U());
            bzzdVar = this;
            str7 = str6;
            i4 = i3;
            i5 = 1;
        }
        eieu eieuVarK5 = eiiy.k("CmsMessageBugleMergeHandlerImpl#restoreAdditionalFields");
        try {
            if (bzzdVar.k.a() && cpyl.a()) {
                cajh cajhVar = bzzdVar.h;
                cajhVar.b(epjfVar, messageIdTypeE.toString(), bindData3.U(), 2);
                cajhVar.c(bindData3.U());
            }
            eieuVarK5.close();
            if (!z) {
                eieuVarK5 = eiiy.k("CmsMessageBugleMergeHandlerImpl#updateCmsLifeCycle");
                try {
                    String[] strArr4 = MessagesTable.a;
                    brdu brduVar2 = new brdu();
                    cpyi cpyiVar = cpyi.MERGED_FROM_CMS;
                    brduVar2.m(cpyiVar);
                    if (!brduVar2.e(messageIdTypeE)) {
                        cqbd cqbdVarE4 = a.e();
                        cqbdVarE4.I("Failed to update Cms lifecycle");
                        cqbdVarE4.A(str7, messageIdTypeE);
                        cqbdVarE4.r();
                        String strU3 = bindData3.U();
                        Object[] objArr = new Object[2];
                        objArr[i4] = messageIdTypeE;
                        objArr[1] = strU3;
                        throw new bzzb(String.format("Failed to update Cms lifecycle, message id = %s. cms_id = %s", objArr));
                    }
                    cqbd cqbdVarC2 = a.c();
                    Object[] objArr2 = new Object[1];
                    objArr2[i4] = cpyiVar;
                    cqbdVarC2.I(String.format("Updated CMS lifecycle to %s", objArr2));
                    cqbdVarC2.r();
                    eieuVarK5.close();
                } finally {
                }
            }
            if (i5 != 0) {
                cqbd cqbdVarC3 = a.c();
                cqbdVarC3.I("Merge successful for message");
                cqbdVarC3.A("BugleDbId", messageIdTypeE);
                cqbdVarC3.A("CmsId", bindData3.U());
                cqbdVarC3.r();
            }
        } finally {
        }
    }
}
