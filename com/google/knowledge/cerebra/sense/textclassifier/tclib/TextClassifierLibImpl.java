package com.google.knowledge.cerebra.sense.textclassifier.tclib;

import android.app.Person;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.os.Process;
import android.provider.ContactsContract;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.view.textclassifier.ConversationAction;
import android.view.textclassifier.ConversationActions;
import android.view.textclassifier.TextClassifier;
import androidx.core.app.RemoteActionCompat;
import androidx.core.graphics.drawable.IconCompat;
import com.android.vcard.VCardConfig;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.knowledge.cerebra.sense.textclassifier.lib3.ActionsSuggestionsModel;
import com.google.knowledge.cerebra.sense.textclassifier.lib3.AnnotatorModel;
import com.google.knowledge.cerebra.sense.textclassifier.lib3.DocumentsAnnotatorModel;
import com.google.knowledge.cerebra.sense.textclassifier.lib3.GuardedNativeModels;
import com.google.knowledge.cerebra.sense.textclassifier.lib3.LangIdModel;
import com.google.knowledge.cerebra.sense.textclassifier.lib3.RemoteActionTemplate;
import com.google.knowledge.cerebra.sense.textclassifier.tclib.TextClassifierLibImpl;
import defpackage.a;
import defpackage.csq;
import defpackage.dbbu;
import defpackage.dbby;
import defpackage.dbca;
import defpackage.dbcb;
import defpackage.ejud;
import defpackage.ejvo;
import defpackage.ejvp;
import defpackage.ejvr;
import defpackage.ejwi;
import defpackage.ejwl;
import defpackage.ejxr;
import defpackage.ekfn;
import defpackage.ekfw;
import defpackage.ekgb;
import defpackage.ekgp;
import defpackage.ekoe;
import defpackage.ekqh;
import defpackage.ekyb;
import defpackage.eooi;
import defpackage.eooq;
import defpackage.eoqg;
import defpackage.eork;
import defpackage.eorv;
import defpackage.eosc;
import defpackage.eufr;
import defpackage.euft;
import defpackage.eufu;
import defpackage.eufv;
import defpackage.eufx;
import defpackage.eufy;
import defpackage.eugm;
import defpackage.eugq;
import defpackage.eugr;
import defpackage.eugt;
import defpackage.eugw;
import defpackage.eugz;
import defpackage.euhb;
import defpackage.euhd;
import defpackage.euhf;
import defpackage.euhz;
import defpackage.euia;
import defpackage.euib;
import defpackage.euid;
import defpackage.euie;
import defpackage.euig;
import defpackage.euih;
import defpackage.euik;
import defpackage.euio;
import defpackage.euiq;
import defpackage.euir;
import defpackage.euit;
import defpackage.euiu;
import defpackage.euiv;
import defpackage.euiw;
import defpackage.euix;
import defpackage.eujb;
import defpackage.eujc;
import defpackage.euje;
import defpackage.eujf;
import defpackage.eujm;
import defpackage.eujn;
import defpackage.eujq;
import defpackage.eujt;
import defpackage.eujw;
import defpackage.eujx;
import defpackage.eujy;
import defpackage.eujz;
import defpackage.euka;
import defpackage.eukb;
import defpackage.eukc;
import defpackage.eukg;
import defpackage.eukj;
import defpackage.eukz;
import defpackage.eulb;
import defpackage.eulc;
import defpackage.eulf;
import defpackage.euli;
import defpackage.eulj;
import defpackage.eulk;
import defpackage.eulp;
import defpackage.eult;
import defpackage.eulu;
import defpackage.eulv;
import defpackage.evrr;
import defpackage.evsn;
import defpackage.evsz;
import defpackage.evtj;
import defpackage.evuq;
import defpackage.exif;
import defpackage.exih;
import defpackage.exik;
import defpackage.kxj;
import defpackage.lah;
import defpackage.lcb;
import j$.time.TimeConversions;
import j$.time.ZonedDateTime;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Function$CC;
import j$.util.stream.Collectors;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.TreeSet;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class TextClassifierLibImpl extends TextClassifierLib {
    private eulc A;
    private boolean C;
    private boolean D;
    private final eujm E;
    public final ListenableFuture c;
    public final eulf d;
    public final euhz e;
    public final eujc f;
    public AnnotatorModel j;
    public GuardedNativeModels k;
    public eufx l;
    public DocumentsAnnotatorModel m;
    public LangIdModel n;
    public eufx o;
    public ActionsSuggestionsModel p;
    public eufx q;
    private final eujq t;
    private final Context u;
    private final eujf v;
    private final eujf w;
    private Date z;
    private static final boolean r = Log.isLoggable("TextClassifierLibImpl", 3);
    private static final long s = TimeUnit.HOURS.toMillis(1);
    public static final ekgb a = ekgb.x("address", "email", "phone", "url", "date", "datetime", "flight");
    public static final ekgb b = ekgb.C("view_calendar", "view_map", "track_flight", "open_url", "send_sms", "call_phone", "send_email", "text_reply", "create_reminder", "share_location", "add_contact", "copy", new String[0]);
    public final ReadWriteLock g = new ReentrantReadWriteLock();
    public final ReadWriteLock h = new ReentrantReadWriteLock();
    public final ReadWriteLock i = new ReentrantReadWriteLock();
    private final ReadWriteLock x = new ReentrantReadWriteLock();
    private final Object y = new Object();
    private final Object B = new Object();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public TextClassifierLibImpl(Context context, eulf eulfVar, eujm eujmVar) {
        if (r) {
            int iMyPid = Process.myPid();
            Log.d("TextClassifierLibImpl", "Init in " + context.getPackageName() + " (PID " + iMyPid + ")");
        }
        context.getClass();
        this.u = context;
        this.d = eulfVar;
        this.E = eujmVar;
        eujq eujqVar = new eujq(new eukz(this));
        this.t = eujqVar;
        eujf eujeVar = new euje(new ejvr() { // from class: eula
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return this.a.j((euli) obj);
            }
        }, new ejxr() { // from class: eukl
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                TextClassifierLibImpl textClassifierLibImpl = this.a;
                textClassifierLibImpl.h.readLock().lock();
                try {
                    LangIdModel langIdModel = textClassifierLibImpl.n;
                    return langIdModel == null ? ejud.a : ejwi.j(Float.valueOf(langIdModel.nativeGetLangIdThreshold(langIdModel.a)));
                } finally {
                    textClassifierLibImpl.h.readLock().unlock();
                }
            }
        }, new ejxr() { // from class: eukm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                TextClassifierLibImpl textClassifierLibImpl = this.a;
                textClassifierLibImpl.h.readLock().lock();
                try {
                    return ejwi.i(textClassifierLibImpl.o);
                } finally {
                    textClassifierLibImpl.h.readLock().unlock();
                }
            }
        });
        this.v = eujeVar;
        euhb euhbVar = (euhb) eulfVar;
        this.w = euhbVar.c.isEmpty() ? eujeVar : new eujt(euhbVar.c);
        this.e = new euhz(context, euhbVar.b);
        this.f = new eujc();
        this.c = eooq.f(eujqVar.a(), new ejvr() { // from class: eukn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return this.a;
            }
        }, eoqg.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v6, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static euix m(AnnotatorModel.ClassificationResult classificationResult, int i, int i2) {
        char c;
        euik euikVar = new euik();
        String str = classificationResult.a;
        euikVar.a = str;
        euikVar.b(classificationResult.b);
        euir euirVar = new euir();
        int iHashCode = str.hashCode();
        if (iHashCode != -1298275357) {
            if (iHashCode != 96801) {
                c = (iHashCode == 951526432 && str.equals("contact")) ? (char) 1 : (char) 65535;
            } else if (str.equals("app")) {
                c = 2;
            }
        } else if (str.equals("entity")) {
            c = 0;
        }
        if (c == 0) {
            byte[] bArr = classificationResult.d;
            String str2 = classificationResult.m;
            try {
                evrr evrrVar = evrr.a;
                evuq evuqVar = evuq.a;
                eugm eugmVar = (eugm) evsn.parseFrom(eugm.a, bArr, evrr.a);
                if (!eugmVar.e.isEmpty()) {
                    euirVar.a = eugmVar.e;
                }
                if (!eugmVar.f.isEmpty()) {
                    euirVar.b = eugmVar.f;
                }
                Iterator<E> it = eugmVar.g.iterator();
                while (it.hasNext()) {
                    euirVar.c((String) it.next());
                }
                int i3 = eugmVar.b;
                if ((i3 & 4) != 0 && (i3 & 8) != 0) {
                    euirVar.c = ekyb.d(eugmVar.h, eugmVar.i);
                }
                if ((i3 & 16) != 0) {
                    euirVar.p = Float.valueOf(eugmVar.j);
                }
                if (eugmVar.d.isEmpty()) {
                    ekqh it2 = eulu.a(eugmVar).iterator();
                    while (it2.hasNext()) {
                        dbbu dbbuVar = (dbbu) it2.next();
                        dbby dbbyVar = dbbuVar.c;
                        if (dbbyVar == null) {
                            dbbyVar = dbby.a;
                        }
                        dbcb dbcbVar = dbbyVar.f;
                        if (dbcbVar == null) {
                            dbcbVar = dbcb.a;
                        }
                        if (dbca.a(dbcbVar.b) == 2) {
                            ekfw ekfwVar = new ekfw();
                            dbby dbbyVar2 = dbbuVar.c;
                            if (dbbyVar2 == null) {
                                dbbyVar2 = dbby.a;
                            }
                            euirVar.d(euiu.a(dbbyVar2.c, Uri.parse(dbcbVar.b == 1 ? (String) dbcbVar.c : ""), ekfwVar, null));
                        }
                    }
                } else {
                    for (exik exikVar : eugmVar.d) {
                        int i4 = ekgb.d;
                        ekfw ekfwVar2 = new ekfw();
                        String str3 = exikVar.c;
                        Uri uri = Uri.parse(exikVar.d);
                        String str4 = exikVar.f;
                        Iterator<T> it3 = new evsz(exikVar.e, exik.a).iterator();
                        while (it3.hasNext()) {
                            int i5 = ((exih) it3.next()).o;
                            ekgp ekgpVar = euiv.a;
                            Integer numValueOf = Integer.valueOf(i5);
                            if (ekgpVar.containsKey(numValueOf)) {
                                ekfwVar2.h((euit) ekgpVar.get(numValueOf));
                            } else {
                                ekfwVar2.h(euit.ACTION_UNSPECIFIED);
                            }
                        }
                        euirVar.d(euiu.a(str3, uri, ekfwVar2, str4));
                    }
                }
                if (str2 != null && !str2.isEmpty()) {
                    euirVar.m = str2;
                }
                for (exif exifVar : eugmVar.k) {
                    euirVar.b(new euiq(exifVar.b, exifVar.c, exifVar.d, exifVar.e));
                }
            } catch (evtj e) {
                throw new IllegalStateException("Invalid model data.", e);
            }
        } else if (c == 1) {
            String str5 = classificationResult.e;
            if (str5 != null) {
                euirVar.d = str5;
            }
            String str6 = classificationResult.f;
            if (str6 != null) {
                euirVar.e = str6;
            }
            String str7 = classificationResult.g;
            if (str7 != null) {
                euirVar.f = str7;
            }
            String str8 = classificationResult.h;
            if (str8 != null) {
                euirVar.g = str8;
            }
            String str9 = classificationResult.i;
            if (str9 != null) {
                euirVar.h = str9;
            }
            String str10 = classificationResult.j;
            if (str10 != null) {
                euirVar.i = str10;
            }
            String str11 = classificationResult.k;
            if (str11 != null) {
                euirVar.j = str11;
            }
            String str12 = classificationResult.l;
            if (str12 != null) {
                euirVar.k = str12;
            }
            String str13 = classificationResult.m;
            if (str13 != null) {
                euirVar.m = str13;
            }
        } else if (c == 2) {
            String str14 = classificationResult.n;
            if (str14 != null) {
                euirVar.n = str14;
            }
            String str15 = classificationResult.o;
            if (str15 != null) {
                euirVar.o = str15;
            }
        }
        Bundle bundle = new Bundle();
        euiw euiwVarA = euirVar.a();
        bundle.putString("textclassifier.extras.KG_MID", euiwVarA.a);
        bundle.putString("textclassifier.extras.KG_TITLE", euiwVarA.b);
        bundle.putStringArrayList("textclassifier.extras.KG_COLLECTION_HRIDS", new ArrayList<>(euiwVarA.c));
        bundle.putSerializable("textclassifier.extras.KG_LAT_LNG", euiwVarA.d);
        bundle.putParcelableArrayList("textclassifier.extras.KG_DEEPLINKS", new ArrayList<>(euiwVarA.e));
        bundle.putString("textclassifier.extras.CONTACT_NAME", euiwVarA.f);
        bundle.putString("textclassifier.extras.CONTACT_GIVEN_NAME", euiwVarA.g);
        bundle.putString("textclassifier.extras.CONTACT_FAMILY_NAME", euiwVarA.h);
        bundle.putString("textclassifier.extras.CONTACT_NICKNAME", euiwVarA.i);
        bundle.putString("textclassifier.extras.CONTACT_EMAIL_ADDRESS", euiwVarA.j);
        bundle.putString("textclassifier.extras.CONTACT_PHONE_NUMBER", euiwVarA.k);
        bundle.putString("textclassifier.extras.CONTACT_ACCOUNT_TYPE", euiwVarA.l);
        bundle.putString("textclassifier.extras.CONTACT_ACCOUNT_NAME", euiwVarA.m);
        bundle.putString("textclassifier.extras.CONTACT_ID", euiwVarA.o);
        bundle.putString("textclassifier.extras.CONTACT_ALTERNATE_NAME", euiwVarA.n);
        bundle.putString("textclassifier.extras.APP_NAME", euiwVarA.p);
        bundle.putString("textclassifier.extras.APP_PACKAGE_NAME", euiwVarA.q);
        Float f = euiwVarA.r;
        if (f != null) {
            bundle.putFloat("textclassifier.extras.KG_TOPICALITY_SCORE", f.floatValue());
        }
        ekfn ekfnVar = euiwVarA.s;
        if (ekfnVar != null && !ekfnVar.isEmpty()) {
            bundle.putParcelableArrayList("textclassifier.extras.BROADER_USER_INTERESTS", new ArrayList<>(ekfnVar));
        }
        euikVar.h = bundle;
        euikVar.i = i;
        euikVar.j = i2;
        String str16 = classificationResult.a;
        if (str16.equals("date") || str16.equals("datetime")) {
            AnnotatorModel.DatetimeResult datetimeResult = classificationResult.c;
            euikVar.b = Long.valueOf(datetimeResult.a);
            euikVar.c = euio.a(datetimeResult.b);
        }
        if (str16.equals("number") || str16.equals("percentage")) {
            euikVar.d = Long.valueOf(classificationResult.s);
            euikVar.e = Double.valueOf(classificationResult.t);
        }
        if (str16.equals("duration")) {
            euikVar.f = Long.valueOf(classificationResult.r);
        }
        byte[] bArr2 = classificationResult.p;
        if (bArr2 != null) {
            euikVar.g = (byte[]) bArr2.clone();
        }
        return euikVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static String n(lah lahVar) {
        return lahVar == null ? "" : lahVar.e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void o() {
        Date date = new Date();
        synchronized (this.y) {
            boolean z = false;
            if (this.z != null && date.getTime() < this.z.getTime() + s) {
                z = true;
            }
            eugz eugzVar = new eugz(kxj.c(this.E.a, "android.permission.READ_CONTACTS"));
            if (z && eugzVar.equals(this.A)) {
                Log.d("TextClassifierLibImpl", "Skipping async model load. Loaded recently, no change to permissions.");
                return;
            }
            this.z = date;
            this.A = eugzVar;
            final ListenableFuture listenableFutureA = this.t.a();
            listenableFutureA.b(new Runnable() { // from class: eujo
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        ((eooi) listenableFutureA).q();
                    } catch (Throwable th) {
                        Log.w("TCRefreshRunner", "Refresh run failed.", th);
                    }
                }
            }, eoqg.a);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eukg
    public final eukb a(euka eukaVar) {
        return i(new eujw(eukaVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eukg
    public final eult b(eulp eulpVar) {
        ekgp ekgpVar = eujy.a;
        return g(eujx.a(null, null, eulpVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.knowledge.cerebra.sense.textclassifier.tclib.TextClassifierLib
    public final ListenableFuture d() {
        if (r) {
            Log.d("TextClassifierLibImpl", "close() in PID " + Process.myPid());
        }
        synchronized (this.B) {
            ejwl.l(!this.C);
            this.C = true;
        }
        return eooq.f(this.t.a(), new ejvr() { // from class: eukr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                ekgb ekgbVar = TextClassifierLibImpl.a;
                return null;
            }
        }, eoqg.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.knowledge.cerebra.sense.textclassifier.tclib.TextClassifierLib
    public final ListenableFuture e() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r14v11, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.knowledge.cerebra.sense.textclassifier.tclib.TextClassifierLib
    public final euih f(euig euigVar) {
        RemoteActionCompat remoteActionCompat;
        int i;
        ActionsSuggestionsModel.ConversationMessage[] conversationMessageArr;
        int iIntValue;
        ReadWriteLock readWriteLock;
        ReadWriteLock readWriteLock2;
        euih euihVarA;
        int i2;
        ReadWriteLock readWriteLock3;
        Collection collection;
        ReadWriteLock readWriteLock4;
        RemoteActionCompat remoteActionCompat2;
        euft euftVarB;
        if (r) {
            Log.d("TextClassifierLibImpl", "suggestConversationActions in PID " + Process.myPid());
        }
        try {
            ((eooi) this.c).q();
            o();
            ReadWriteLock readWriteLock5 = this.g;
            readWriteLock5.readLock().lock();
            ReadWriteLock readWriteLock6 = this.i;
            readWriteLock6.readLock().lock();
            try {
                if (this.p == null) {
                    int i3 = ekgb.d;
                    return euih.d(ekoe.a).a();
                }
                List<euie> list = euigVar.a;
                eujf eujfVar = this.w;
                ArrayList arrayList = new ArrayList();
                for (euie euieVar : list) {
                    if (!TextUtils.isEmpty(euieVar.d)) {
                        arrayList.add(euieVar);
                    }
                }
                if (arrayList.isEmpty()) {
                    conversationMessageArr = new ActionsSuggestionsModel.ConversationMessage[0];
                    remoteActionCompat = null;
                    i = 1;
                } else {
                    ArrayDeque arrayDeque = new ArrayDeque();
                    ejvp ejvpVar = eugq.a;
                    csq csqVar = new csq();
                    int i4 = 1;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        euie euieVar2 = (euie) arrayList.get(size);
                        ejvo ejvoVar = new ejvo(eugq.a, euieVar2.c);
                        if (eugq.b.equals(ejvoVar)) {
                            iIntValue = 0;
                        } else {
                            Integer numValueOf = (Integer) csqVar.get(ejvoVar);
                            if (numValueOf == null) {
                                numValueOf = Integer.valueOf(i4);
                                csqVar.put(ejvoVar, numValueOf);
                                i4++;
                            }
                            iIntValue = numValueOf.intValue();
                        }
                        CharSequence charSequence = euieVar2.d;
                        arrayDeque.push(new ActionsSuggestionsModel.ConversationMessage(iIntValue, charSequence.toString(), TimeZone.getDefault().getID(), eujfVar.b(charSequence)));
                    }
                    remoteActionCompat = null;
                    i = 1;
                    conversationMessageArr = (ActionsSuggestionsModel.ConversationMessage[]) arrayDeque.toArray(new ActionsSuggestionsModel.ConversationMessage[arrayDeque.size()]);
                }
                if (conversationMessageArr.length == 0) {
                    int i5 = ekgb.d;
                    euihVarA = euih.d(ekoe.a).a();
                    readWriteLock = readWriteLock5;
                    readWriteLock2 = readWriteLock6;
                } else {
                    ActionsSuggestionsModel.Conversation conversation = new ActionsSuggestionsModel.Conversation(conversationMessageArr);
                    ActionsSuggestionsModel actionsSuggestionsModel = this.p;
                    Context context = this.u;
                    String strA = eufr.a(context);
                    AnnotatorModel annotatorModel = this.j;
                    ActionsSuggestionsModel.ActionSuggestions actionSuggestionsNativeSuggestActions = actionsSuggestionsModel.nativeSuggestActions(actionsSuggestionsModel.a, conversation, null, annotatorModel != null ? annotatorModel.a() : 0L, context, strA, true);
                    Collection collectionB = euigVar.b.b(b);
                    ArrayList<euib> arrayList2 = new ArrayList();
                    ActionsSuggestionsModel.ActionSuggestion[] actionSuggestionArr = actionSuggestionsNativeSuggestActions.a;
                    int length = actionSuggestionArr.length;
                    int i6 = 0;
                    while (i6 < length) {
                        ActionsSuggestionsModel.ActionSuggestion actionSuggestion = actionSuggestionArr[i6];
                        String str = actionSuggestion.b;
                        if (collectionB.contains(str)) {
                            ArrayList arrayList3 = new ArrayList();
                            ActionsSuggestionsModel.Slot[] slotArr = actionSuggestion.g;
                            if (slotArr != null) {
                                readWriteLock3 = readWriteLock5;
                                int length2 = slotArr.length;
                                collection = collectionB;
                                int i7 = 0;
                                while (i7 < length2) {
                                    int i8 = length2;
                                    ActionsSuggestionsModel.Slot slot = slotArr[i7];
                                    arrayList3.add(new eugw(slot.a, slot.b, slot.c, slot.d, slot.e));
                                    i7++;
                                    length2 = i8;
                                }
                            } else {
                                readWriteLock3 = readWriteLock5;
                                collection = collectionB;
                            }
                            str.getClass();
                            float f = actionSuggestion.c;
                            String str2 = actionSuggestion.a;
                            ekgb ekgbVarN = ekgb.n(arrayList3);
                            Bundle bundle = new Bundle();
                            RemoteActionTemplate[] remoteActionTemplateArr = actionSuggestion.f;
                            ekgb ekgbVarB = remoteActionTemplateArr == null ? ekoe.a : eufv.b(remoteActionTemplateArr);
                            if (ekgbVarB.isEmpty() || (euftVarB = ((eufu) ekgbVarB.get(0)).b(context)) == null) {
                                readWriteLock4 = readWriteLock6;
                                remoteActionCompat2 = remoteActionCompat;
                            } else {
                                remoteActionCompat2 = euftVarB.b;
                                readWriteLock4 = readWriteLock6;
                                bundle.putParcelable("action-intent", euftVarB.a);
                            }
                            bundle.putByteArray("serialized-entities-data", actionSuggestion.e);
                            bundle.putParcelable("entities-extras", eufv.a(actionSuggestion.d));
                            arrayList2.add(euia.a(remoteActionCompat2, str2, bundle, ekgbVarN));
                        } else {
                            readWriteLock3 = readWriteLock5;
                            collection = collectionB;
                            readWriteLock4 = readWriteLock6;
                        }
                        i6++;
                        collectionB = collection;
                        readWriteLock5 = readWriteLock3;
                        readWriteLock6 = readWriteLock4;
                    }
                    readWriteLock = readWriteLock5;
                    readWriteLock2 = readWriteLock6;
                    csq csqVar2 = new csq();
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        Pair pairA = eugr.a((euib) it.next());
                        if (pairA != null) {
                            csqVar2.put(pairA, Integer.valueOf((csqVar2.containsKey(pairA) ? ((Integer) csqVar2.get(pairA)).intValue() : 0) + 1));
                        }
                    }
                    List arrayList4 = new ArrayList();
                    for (euib euibVar : arrayList2) {
                        Pair pairA2 = eugr.a(euibVar);
                        if (pairA2 == null || ((Integer) csqVar2.get(pairA2)).intValue() == (i2 = i)) {
                            arrayList4.add(euibVar);
                            i = 1;
                        } else {
                            i = i2;
                        }
                    }
                    if (arrayList4.size() > 4) {
                        arrayList4 = arrayList4.subList(0, 4);
                    }
                    ejwi ejwiVarI = ejwi.i(this.q);
                    ejwi ejwiVarI2 = ejwi.i(this.l);
                    ejwi ejwiVarA = eujfVar.a();
                    int i9 = ekgb.d;
                    ekfw ekfwVar = new ekfw();
                    for (euie euieVar3 : list) {
                        ekfwVar.h(Integer.valueOf(Arrays.hashCode(new Object[]{euieVar3.c, euieVar3.d, remoteActionCompat})));
                    }
                    String strA2 = eufy.a(Arrays.hashCode(new Object[]{ekfwVar, context.getPackageName()}), ekgb.t(ejwiVarI, ejwiVarI2, ejwiVarA));
                    euid euidVarD = euih.d(arrayList4);
                    ((eugt) euidVarD).b = strA2;
                    euidVarD.b(actionSuggestionsNativeSuggestActions.b);
                    euihVarA = euidVarD.a();
                }
                readWriteLock.readLock().unlock();
                readWriteLock2.readLock().unlock();
                return euihVarA;
            } finally {
                this.g.readLock().unlock();
                this.i.readLock().unlock();
            }
        } catch (InterruptedException | CancellationException | ExecutionException e) {
            if (!((euhb) this.d).a) {
                throw new IllegalStateException("Failed to initialize.", e);
            }
            Log.w("TextClassifierLibImpl", "Failed to initialize, using the fallback.");
            eukg eukgVar = eukc.a(this.u).a;
            eujn.c();
            if (Build.VERSION.SDK_INT < 29) {
                eukg.c();
                int i10 = ekgb.d;
                return euih.d(ekoe.a).a();
            }
            TextClassifier textClassifier = ((eujn) eukgVar).a;
            ConversationActions.Request.Builder typeConfig = new ConversationActions.Request.Builder((List) Collection.EL.stream(euigVar.a).map(new Function() { // from class: euif
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    euie euieVar4 = (euie) obj;
                    kxa kxaVar = euieVar4.c;
                    Person.Builder name = new Person.Builder().setName(kxaVar.a);
                    IconCompat iconCompat = kxaVar.b;
                    return new ConversationActions.Message.Builder(name.setIcon(iconCompat != null ? iconCompat.c() : null).setUri(kxaVar.c).setKey(kxaVar.d).setBot(kxaVar.e).setImportant(kxaVar.f).build()).setText(euieVar4.d).setReferenceTime(TimeConversions.convert((ZonedDateTime) null)).setExtras(euieVar4.e).build();
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }).collect(Collectors.toList())).setHints(euigVar.c).setExtras(euigVar.d).setTypeConfig(euigVar.b.a());
            typeConfig.setMaxSuggestions(4);
            ConversationActions conversationActionsSuggestConversationActions = textClassifier.suggestConversationActions(typeConfig.build());
            if (conversationActionsSuggestConversationActions == null) {
                return null;
            }
            euid euidVarD2 = euih.d((List) Collection.EL.stream(conversationActionsSuggestConversationActions.getConversationActions()).map(new Function() { // from class: euic
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    ConversationAction conversationActionM489m = ied$$ExternalSyntheticApiModelOutline0.m489m(obj);
                    if (conversationActionM489m == null) {
                        return null;
                    }
                    conversationActionM489m.getType().getClass();
                    RemoteActionCompat remoteActionCompatA = conversationActionM489m.getAction() == null ? null : RemoteActionCompat.a(conversationActionM489m.getAction());
                    conversationActionM489m.getConfidenceScore();
                    return euia.a(remoteActionCompatA, conversationActionM489m.getTextReply(), conversationActionM489m.getExtras(), null);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }).collect(Collectors.toList()));
            ((eugt) euidVarD2).b = conversationActionsSuggestConversationActions.getId();
            return euidVarD2.a();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.knowledge.cerebra.sense.textclassifier.tclib.TextClassifierLib
    public final eult g(eujy eujyVar) {
        int i;
        AnnotatorModel.AnnotatedSpan[] annotatedSpanArr;
        if (r) {
            Log.d("TextClassifierLibImpl", "generateLinks in PID " + Process.myPid());
        }
        try {
            ((eooi) this.c).q();
            o();
            eulp eulpVar = eujyVar.b;
            String string = eulpVar.a.toString();
            String strN = n(null);
            string.getClass();
            ArrayList arrayList = new ArrayList();
            ArrayList<List> arrayList2 = new ArrayList();
            java.util.Collection collectionB = eulpVar.b.b(a);
            ReadWriteLock readWriteLock = this.g;
            readWriteLock.readLock().lock();
            try {
                if (this.j != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    String id = TimeZone.getDefault().getID();
                    AnnotatorModel annotatorModel = this.j;
                    AnnotatorModel.AnnotatedSpan[] annotatedSpanArrNativeAnnotate = annotatorModel.nativeAnnotate(annotatorModel.a, string, new AnnotatorModel.AnnotationOptions(jCurrentTimeMillis, id, strN, this.v.b(string), collectionB, ((eukj) eujy.a.getOrDefault(Integer.valueOf(eulpVar.c.deepCopy().getInt("textclassifier.extras.ANNOTATION_USECASE")), eukj.SMART)).c));
                    if (annotatedSpanArrNativeAnnotate == null) {
                        Log.e("TextClassifierLibImpl", "[generateLinks] nativeClassifier.annotate returns null!");
                    } else {
                        int length = annotatedSpanArrNativeAnnotate.length;
                        int i2 = 0;
                        while (i2 < length) {
                            AnnotatorModel.AnnotatedSpan annotatedSpan = annotatedSpanArrNativeAnnotate[i2];
                            csq csqVar = new csq();
                            AnnotatorModel.ClassificationResult[] classificationResultArr = annotatedSpan.c;
                            int length2 = classificationResultArr.length;
                            if (length2 == 0) {
                                i = length;
                                annotatedSpanArr = annotatedSpanArrNativeAnnotate;
                            } else {
                                ArrayList arrayList3 = new ArrayList();
                                int i3 = 0;
                                while (i3 < length2) {
                                    AnnotatorModel.ClassificationResult classificationResult = classificationResultArr[i3];
                                    csqVar.put(classificationResult.a, Float.valueOf(classificationResult.b));
                                    arrayList3.add(m(classificationResult, annotatedSpan.a, annotatedSpan.b));
                                    i3++;
                                    length = length;
                                    annotatedSpanArrNativeAnnotate = annotatedSpanArrNativeAnnotate;
                                }
                                i = length;
                                annotatedSpanArr = annotatedSpanArrNativeAnnotate;
                                eulk.b(annotatedSpan.a, annotatedSpan.b, csqVar, arrayList);
                                arrayList2.add(arrayList3);
                            }
                            i2++;
                            length = i;
                            annotatedSpanArrNativeAnnotate = annotatedSpanArr;
                        }
                    }
                }
                if (this.j == null && ((euhb) this.d).a) {
                    readWriteLock.readLock().unlock();
                    return eukc.a(this.u).a.b(eulpVar);
                }
                ArrayList<Bundle> arrayList4 = new ArrayList();
                for (List list : arrayList2) {
                    Bundle bundle = new Bundle();
                    eujb.a(list, bundle);
                    arrayList4.add(bundle);
                }
                Bundle bundle2 = new Bundle();
                ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>();
                for (Bundle bundle3 : arrayList4) {
                    bundle3.getClass();
                    arrayList5.add(bundle3.deepCopy());
                }
                bundle2.putParcelableArrayList("gms.textclassifier.text_link_extras", arrayList5);
                eult eultVarA = eulk.a(string, arrayList, bundle2);
                readWriteLock.readLock().unlock();
                return eultVarA;
            } catch (Throwable th) {
                this.g.readLock().unlock();
                throw th;
            }
        } catch (InterruptedException | CancellationException | ExecutionException e) {
            if (!((euhb) this.d).a) {
                throw new IllegalStateException("Failed to initialize.", e);
            }
            Log.w("TextClassifierLibImpl", "Failed to initialize, using the fallback.");
            return eukc.a(this.u).a.b(eujyVar.b);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.knowledge.cerebra.sense.textclassifier.tclib.TextClassifierLib
    public long getNativeGuardedNativeModelsPointer() {
        return this.k.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ListenableFuture h(eosc eoscVar) {
        synchronized (this.B) {
            if (this.D) {
                return eork.i(eulb.a);
            }
            if (this.C) {
                this.D = true;
                return eoscVar.submit(new Callable() { // from class: eukk
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        elee eleeVar = new elee();
                        final TextClassifierLibImpl textClassifierLibImpl = this.a;
                        eleeVar.a(new Closeable() { // from class: euko
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.io.Closeable, java.lang.AutoCloseable
                            public final void close() {
                                textClassifierLibImpl.l();
                            }
                        });
                        eleeVar.a(new Closeable() { // from class: eukp
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.io.Closeable, java.lang.AutoCloseable
                            public final void close() {
                                TextClassifierLibImpl textClassifierLibImpl2 = textClassifierLibImpl;
                                textClassifierLibImpl2.h.writeLock().lock();
                                try {
                                    LangIdModel langIdModel = textClassifierLibImpl2.n;
                                    if (langIdModel != null) {
                                        langIdModel.close();
                                        textClassifierLibImpl2.n = null;
                                        textClassifierLibImpl2.o = null;
                                    }
                                } finally {
                                    textClassifierLibImpl2.h.writeLock().unlock();
                                }
                            }
                        });
                        eleeVar.a(new Closeable() { // from class: eukq
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.io.Closeable, java.lang.AutoCloseable
                            public final void close() {
                                textClassifierLibImpl.k();
                            }
                        });
                        eleeVar.a(textClassifierLibImpl.k);
                        euhb euhbVar = (euhb) textClassifierLibImpl.d;
                        eleeVar.a(euhbVar.d);
                        eleeVar.a(euhbVar.e);
                        eleeVar.a(euhbVar.f);
                        eleeVar.a(euhbVar.g);
                        eleeVar.a(euhbVar.h);
                        eleeVar.a(euhbVar.i);
                        eleeVar.a(euhbVar.j);
                        eleeVar.a(textClassifierLibImpl.e);
                        eleeVar.a(textClassifierLibImpl.m);
                        eleeVar.a(euhbVar.k);
                        eleeVar.close();
                        return eulb.a;
                    }
                });
            }
            synchronized (this.y) {
                this.z = new Date();
            }
            if (this.k == null) {
                try {
                    this.k = new GuardedNativeModels();
                } catch (UnsatisfiedLinkError e) {
                    return eork.h(e);
                }
            }
            this.x.writeLock().lock();
            try {
                try {
                    if (this.m == null) {
                        this.m = new DocumentsAnnotatorModel();
                    }
                    this.x.writeLock().unlock();
                    ListenableFuture listenableFuture = eorv.a;
                    final euhz euhzVar = this.e;
                    euhzVar.getClass();
                    this.f.getClass();
                    ListenableFuture listenableFutureF = eooq.f(eork.f(listenableFuture, listenableFuture, listenableFuture, listenableFuture, eoscVar.submit(new Callable() { // from class: euks
                        /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION, THROW, IF] complete} */
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:116:0x0112 */
                        /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
                        /* JADX DEBUG: Finally have unexpected throw blocks count: 3, expect 1 */
                        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                        /* JADX WARN: Can't wrap try/catch for region: R(15:5|(6:120|6|7|118|8|9)|(8:(2:137|10)|(3:129|12|(6:14|(1:23)(4:20|21|126|22)|24|25|(1:(1:(1:(1:141)(2:45|142))(2:46|143))(2:47|144))(2:48|145)|44)(18:140|51|(1:53)|67|(2:70|68)|146|71|(4:74|(2:76|148)(1:149)|77|72)|147|78|121|79|128|80|(4:82|131|83|(1:85))|97|107|(2:109|110)(1:154)))|128|80|(0)|97|107|(0)(0))|139|51|(0)|67|(1:68)|146|71|(1:72)|147|78|121|79) */
                        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                        /* JADX WARN: Removed duplicated region for block: B:109:0x02ba  */
                        /* JADX WARN: Removed duplicated region for block: B:114:0x02c3  */
                        /* JADX WARN: Removed duplicated region for block: B:154:? A[RETURN, SYNTHETIC] */
                        /* JADX WARN: Removed duplicated region for block: B:39:0x00ba  */
                        /* JADX WARN: Removed duplicated region for block: B:53:0x00fa A[PHI: r3 r8 r9 r17
                          0x00fa: PHI (r3v6 boolean) = (r3v14 boolean), (r3v15 boolean) binds: [B:65:0x0119, B:52:0x00f8] A[DONT_GENERATE, DONT_INLINE]
                          0x00fa: PHI (r8v2 android.database.Cursor) = (r8v15 android.database.Cursor), (r8v18 android.database.Cursor) binds: [B:65:0x0119, B:52:0x00f8] A[DONT_GENERATE, DONT_INLINE]
                          0x00fa: PHI (r9v3 java.util.HashMap) = (r9v7 java.util.HashMap), (r9v11 java.util.HashMap) binds: [B:65:0x0119, B:52:0x00f8] A[DONT_GENERATE, DONT_INLINE]
                          0x00fa: PHI (r17v4 android.database.Cursor) = (r17v6 android.database.Cursor), (r17v7 android.database.Cursor) binds: [B:65:0x0119, B:52:0x00f8] A[DONT_GENERATE, DONT_INLINE]] */
                        /* JADX WARN: Removed duplicated region for block: B:70:0x012e A[LOOP:1: B:68:0x0125->B:70:0x012e, LOOP_END] */
                        /* JADX WARN: Removed duplicated region for block: B:74:0x01bd  */
                        /* JADX WARN: Removed duplicated region for block: B:82:0x0264 A[Catch: all -> 0x0274, TRY_LEAVE, TryCatch #7 {all -> 0x0274, blocks: (B:80:0x025d, B:82:0x0264, B:85:0x0270, B:96:0x0282, B:95:0x027f, B:83:0x026a, B:92:0x027a), top: B:128:0x025d, inners: #9, #11 }] */
                        /* JADX WARN: Type inference failed for: r3v11 */
                        /* JADX WARN: Type inference failed for: r3v12 */
                        /* JADX WARN: Type inference failed for: r3v13 */
                        /* JADX WARN: Type inference failed for: r3v7, types: [boolean, int] */
                        @Override // java.util.concurrent.Callable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final Object call() throws Throwable {
                            HashMap map;
                            boolean z;
                            Cursor cursor;
                            Cursor cursor2;
                            boolean z2;
                            Cursor cursorQuery;
                            boolean z3;
                            ?? r3;
                            evqs evqsVarB;
                            eugc eugcVar;
                            eujl eujlVarA;
                            Object obj;
                            HashMap map2;
                            char c;
                            euhz euhzVar2 = euhzVar;
                            if (euhzVar2.b == null) {
                                return null;
                            }
                            eufz eufzVar = (eufz) eugc.a.createBuilder();
                            ContentResolver contentResolver = euhzVar2.a.getContentResolver();
                            String[] strArr = euhy.a;
                            HashMap map3 = new HashMap();
                            HashMap map4 = new HashMap();
                            TreeSet<String> treeSet = new TreeSet();
                            try {
                                try {
                                    try {
                                        z2 = true;
                                        cursor = null;
                                    } catch (SecurityException unused) {
                                        map = map3;
                                        z = true;
                                        cursor = null;
                                        z2 = z;
                                        cursorQuery = cursor;
                                        Log.w("ContactListBuilder", "Permission to read contacts not granted.");
                                        r3 = z2;
                                        z3 = z2;
                                        if (cursorQuery != null) {
                                        }
                                        ArrayList<eugb> arrayList = new ArrayList();
                                        while (r5.hasNext()) {
                                        }
                                        while (r0.hasNext()) {
                                        }
                                        eufzVar.copyOnWrite();
                                        eugc eugcVar2 = (eugc) eufzVar.instance;
                                        eugcVar2.b |= r3;
                                        eugcVar2.d = 4;
                                        eufzVar.copyOnWrite();
                                        eugc eugcVar3 = (eugc) eufzVar.instance;
                                        eugcVar3.b |= 2;
                                        eugcVar3.e = 20;
                                        euki eukiVar = euhzVar2.b;
                                        eufzVar.copyOnWrite();
                                        eugc eugcVar4 = (eugc) eufzVar.instance;
                                        eugcVar4.b |= 4;
                                        eugy eugyVar = (eugy) eukiVar;
                                        eugcVar4.f = eugyVar.a;
                                        eufzVar.copyOnWrite();
                                        eugc eugcVar5 = (eugc) eufzVar.instance;
                                        eugcVar5.b = 8 | eugcVar5.b;
                                        eugcVar5.g = eugyVar.b;
                                        eufzVar.copyOnWrite();
                                        eugc eugcVar6 = (eugc) eufzVar.instance;
                                        eugcVar6.b |= 16;
                                        eugcVar6.h = false;
                                        eufzVar.copyOnWrite();
                                        eugc eugcVar7 = (eugc) eufzVar.instance;
                                        eugcVar7.b |= 32;
                                        eugcVar7.i = eugyVar.c;
                                        eufzVar.copyOnWrite();
                                        eugc eugcVar8 = (eugc) eufzVar.instance;
                                        eugcVar8.b |= 64;
                                        eugcVar8.j = false;
                                        evqsVarB = evqs.b;
                                        eujlVarA = ((eugy) eukiVar).d.a();
                                        obj = ((eugv) eujlVarA).b;
                                        if (obj != null) {
                                        }
                                        eujlVarA.close();
                                        eufzVar.copyOnWrite();
                                        eugc eugcVar9 = (eugc) eufzVar.instance;
                                        evqsVarB.getClass();
                                        eugcVar9.b |= 128;
                                        eugcVar9.k = evqsVarB;
                                        eugcVar = (eugc) eufzVar.build();
                                        if (!eugcVar.equals(euhzVar2.c)) {
                                        }
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    cursor = null;
                                }
                            } catch (SecurityException unused2) {
                                map = map3;
                                z = true;
                            }
                            try {
                                try {
                                    cursorQuery = contentResolver.query(ContactsContract.Data.CONTENT_URI, euhy.a, null, null, null);
                                } catch (SecurityException unused3) {
                                    map = map3;
                                    z2 = z2;
                                    cursorQuery = cursor;
                                    Log.w("ContactListBuilder", "Permission to read contacts not granted.");
                                    r3 = z2;
                                    z3 = z2;
                                    if (cursorQuery != null) {
                                    }
                                    ArrayList<eugb> arrayList2 = new ArrayList();
                                    while (r5.hasNext()) {
                                    }
                                    while (r0.hasNext()) {
                                    }
                                    eufzVar.copyOnWrite();
                                    eugc eugcVar22 = (eugc) eufzVar.instance;
                                    eugcVar22.b |= r3;
                                    eugcVar22.d = 4;
                                    eufzVar.copyOnWrite();
                                    eugc eugcVar32 = (eugc) eufzVar.instance;
                                    eugcVar32.b |= 2;
                                    eugcVar32.e = 20;
                                    euki eukiVar2 = euhzVar2.b;
                                    eufzVar.copyOnWrite();
                                    eugc eugcVar42 = (eugc) eufzVar.instance;
                                    eugcVar42.b |= 4;
                                    eugy eugyVar2 = (eugy) eukiVar2;
                                    eugcVar42.f = eugyVar2.a;
                                    eufzVar.copyOnWrite();
                                    eugc eugcVar52 = (eugc) eufzVar.instance;
                                    eugcVar52.b = 8 | eugcVar52.b;
                                    eugcVar52.g = eugyVar2.b;
                                    eufzVar.copyOnWrite();
                                    eugc eugcVar62 = (eugc) eufzVar.instance;
                                    eugcVar62.b |= 16;
                                    eugcVar62.h = false;
                                    eufzVar.copyOnWrite();
                                    eugc eugcVar72 = (eugc) eufzVar.instance;
                                    eugcVar72.b |= 32;
                                    eugcVar72.i = eugyVar2.c;
                                    eufzVar.copyOnWrite();
                                    eugc eugcVar82 = (eugc) eufzVar.instance;
                                    eugcVar82.b |= 64;
                                    eugcVar82.j = false;
                                    evqsVarB = evqs.b;
                                    eujlVarA = ((eugy) eukiVar2).d.a();
                                    obj = ((eugv) eujlVarA).b;
                                    if (obj != null) {
                                    }
                                    eujlVarA.close();
                                    eufzVar.copyOnWrite();
                                    eugc eugcVar92 = (eugc) eufzVar.instance;
                                    evqsVarB.getClass();
                                    eugcVar92.b |= 128;
                                    eugcVar92.k = evqsVarB;
                                    eugcVar = (eugc) eufzVar.build();
                                    if (!eugcVar.equals(euhzVar2.c)) {
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    cursor2 = cursor;
                                    if (cursor2 != null) {
                                    }
                                    throw th;
                                }
                                while (cursorQuery != null) {
                                    try {
                                        try {
                                        } catch (SecurityException unused4) {
                                            map = map3;
                                        }
                                        if (!cursorQuery.moveToNext()) {
                                            map = map3;
                                            r3 = z2;
                                            z3 = z2;
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                                r3 = z3;
                                            }
                                            ArrayList<eugb> arrayList22 = new ArrayList();
                                            for (String str : treeSet) {
                                                final euga eugaVar = (euga) eugb.a.createBuilder();
                                                eugaVar.getClass();
                                                euhy.a(str, r3, new euhx() { // from class: euhm
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.euhx
                                                    public final void a(String str2) {
                                                        euga eugaVar2 = eugaVar;
                                                        eugaVar2.copyOnWrite();
                                                        eugb eugbVar = (eugb) eugaVar2.instance;
                                                        eugb eugbVar2 = eugb.a;
                                                        str2.getClass();
                                                        eugbVar.b |= 1;
                                                        eugbVar.c = str2;
                                                    }
                                                }, map);
                                                euhy.a(str, 2, new euhx() { // from class: euhn
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.euhx
                                                    public final void a(String str2) {
                                                        euga eugaVar2 = eugaVar;
                                                        eugaVar2.copyOnWrite();
                                                        eugb eugbVar = (eugb) eugaVar2.instance;
                                                        eugb eugbVar2 = eugb.a;
                                                        str2.getClass();
                                                        eugbVar.b |= 2;
                                                        eugbVar.d = str2;
                                                    }
                                                }, map);
                                                euhy.a(str, 3, new euhx() { // from class: euho
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.euhx
                                                    public final void a(String str2) {
                                                        euga eugaVar2 = eugaVar;
                                                        eugaVar2.copyOnWrite();
                                                        eugb eugbVar = (eugb) eugaVar2.instance;
                                                        eugb eugbVar2 = eugb.a;
                                                        str2.getClass();
                                                        eugbVar.b |= 4;
                                                        eugbVar.e = str2;
                                                    }
                                                }, map);
                                                euhy.a(str, 4, new euhx() { // from class: euhp
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.euhx
                                                    public final void a(String str2) {
                                                        euga eugaVar2 = eugaVar;
                                                        eugaVar2.copyOnWrite();
                                                        eugb eugbVar = (eugb) eugaVar2.instance;
                                                        eugb eugbVar2 = eugb.a;
                                                        str2.getClass();
                                                        eugbVar.b |= 8;
                                                        eugbVar.f = str2;
                                                    }
                                                }, map);
                                                euhy.a(str, 5, new euhx() { // from class: euhq
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.euhx
                                                    public final void a(String str2) {
                                                        euga eugaVar2 = eugaVar;
                                                        eugaVar2.copyOnWrite();
                                                        eugb eugbVar = (eugb) eugaVar2.instance;
                                                        eugb eugbVar2 = eugb.a;
                                                        str2.getClass();
                                                        eugbVar.b |= 16;
                                                        eugbVar.g = str2;
                                                    }
                                                }, map);
                                                euhy.a(str, 6, new euhx() { // from class: euhr
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.euhx
                                                    public final void a(String str2) {
                                                        euga eugaVar2 = eugaVar;
                                                        eugaVar2.copyOnWrite();
                                                        eugb eugbVar = (eugb) eugaVar2.instance;
                                                        eugb eugbVar2 = eugb.a;
                                                        str2.getClass();
                                                        eugbVar.b |= 32;
                                                        eugbVar.h = str2;
                                                    }
                                                }, map);
                                                euhy.a(str, 7, new euhx() { // from class: euhs
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.euhx
                                                    public final void a(String str2) {
                                                        euga eugaVar2 = eugaVar;
                                                        eugaVar2.copyOnWrite();
                                                        eugb eugbVar = (eugb) eugaVar2.instance;
                                                        eugb eugbVar2 = eugb.a;
                                                        str2.getClass();
                                                        eugbVar.b |= 64;
                                                        eugbVar.i = str2;
                                                    }
                                                }, map);
                                                euhy.a(str, 8, new euhx() { // from class: euht
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.euhx
                                                    public final void a(String str2) {
                                                        euga eugaVar2 = eugaVar;
                                                        eugaVar2.copyOnWrite();
                                                        eugb eugbVar = (eugb) eugaVar2.instance;
                                                        eugb eugbVar2 = eugb.a;
                                                        str2.getClass();
                                                        eugbVar.b |= 1024;
                                                        eugbVar.m = str2;
                                                    }
                                                }, map);
                                                euhy.a(str, 9, new euhx() { // from class: euhu
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.euhx
                                                    public final void a(String str2) {
                                                        euga eugaVar2 = eugaVar;
                                                        eugaVar2.copyOnWrite();
                                                        eugb eugbVar = (eugb) eugaVar2.instance;
                                                        eugb eugbVar2 = eugb.a;
                                                        str2.getClass();
                                                        eugbVar.b |= 128;
                                                        eugbVar.j = str2;
                                                    }
                                                }, map);
                                                euhy.a(str, 10, new euhx() { // from class: euhv
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.euhx
                                                    public final void a(String str2) {
                                                        euga eugaVar2 = eugaVar;
                                                        eugaVar2.copyOnWrite();
                                                        eugb eugbVar = (eugb) eugaVar2.instance;
                                                        eugb eugbVar2 = eugb.a;
                                                        str2.getClass();
                                                        eugbVar.b |= 256;
                                                        eugbVar.k = str2;
                                                    }
                                                }, map);
                                                eugaVar.copyOnWrite();
                                                eugb eugbVar = (eugb) eugaVar.instance;
                                                str.getClass();
                                                eugbVar.b |= 512;
                                                eugbVar.l = str;
                                                arrayList22.add((eugb) eugaVar.build());
                                            }
                                            for (eugb eugbVar2 : arrayList22) {
                                                eufzVar.copyOnWrite();
                                                eugc eugcVar10 = (eugc) eufzVar.instance;
                                                eugbVar2.getClass();
                                                evtg evtgVar = eugcVar10.c;
                                                if (!evtgVar.c()) {
                                                    eugcVar10.c = evsn.mutableCopy(evtgVar);
                                                }
                                                eugcVar10.c.add(eugbVar2);
                                            }
                                            eufzVar.copyOnWrite();
                                            eugc eugcVar222 = (eugc) eufzVar.instance;
                                            eugcVar222.b |= r3;
                                            eugcVar222.d = 4;
                                            eufzVar.copyOnWrite();
                                            eugc eugcVar322 = (eugc) eufzVar.instance;
                                            eugcVar322.b |= 2;
                                            eugcVar322.e = 20;
                                            euki eukiVar22 = euhzVar2.b;
                                            eufzVar.copyOnWrite();
                                            eugc eugcVar422 = (eugc) eufzVar.instance;
                                            eugcVar422.b |= 4;
                                            eugy eugyVar22 = (eugy) eukiVar22;
                                            eugcVar422.f = eugyVar22.a;
                                            eufzVar.copyOnWrite();
                                            eugc eugcVar522 = (eugc) eufzVar.instance;
                                            eugcVar522.b = 8 | eugcVar522.b;
                                            eugcVar522.g = eugyVar22.b;
                                            eufzVar.copyOnWrite();
                                            eugc eugcVar622 = (eugc) eufzVar.instance;
                                            eugcVar622.b |= 16;
                                            eugcVar622.h = false;
                                            eufzVar.copyOnWrite();
                                            eugc eugcVar722 = (eugc) eufzVar.instance;
                                            eugcVar722.b |= 32;
                                            eugcVar722.i = eugyVar22.c;
                                            eufzVar.copyOnWrite();
                                            eugc eugcVar822 = (eugc) eufzVar.instance;
                                            eugcVar822.b |= 64;
                                            eugcVar822.j = false;
                                            evqsVarB = evqs.b;
                                            eujlVarA = ((eugy) eukiVar22).d.a();
                                            obj = ((eugv) eujlVarA).b;
                                            if (obj != null) {
                                                FileInputStream fileInputStreamCreateInputStream = ((euhk) obj).createInputStream();
                                                try {
                                                    evqsVarB = evqs.B(fileInputStreamCreateInputStream);
                                                    if (fileInputStreamCreateInputStream != null) {
                                                        fileInputStreamCreateInputStream.close();
                                                    }
                                                } finally {
                                                }
                                            }
                                            eujlVarA.close();
                                            eufzVar.copyOnWrite();
                                            eugc eugcVar922 = (eugc) eufzVar.instance;
                                            evqsVarB.getClass();
                                            eugcVar922.b |= 128;
                                            eugcVar922.k = evqsVarB;
                                            eugcVar = (eugc) eufzVar.build();
                                            if (!eugcVar.equals(euhzVar2.c)) {
                                                return cursor;
                                            }
                                            euhzVar2.c = eugcVar;
                                            euhzVar2.d = r3;
                                            return cursor;
                                        }
                                        int columnIndex = cursorQuery.getColumnIndex("account_type");
                                        if (columnIndex < 0 || cursorQuery.isNull(columnIndex) || !"com.google".equals(cursorQuery.getString(columnIndex))) {
                                            map = map3;
                                            map2 = map4;
                                        } else {
                                            map = map3;
                                            map2 = map4;
                                            try {
                                                euhy.b("sourceid", 8, cursorQuery, map, map2, treeSet);
                                            } catch (SecurityException unused5) {
                                                Log.w("ContactListBuilder", "Permission to read contacts not granted.");
                                                r3 = z2;
                                                z3 = z2;
                                                if (cursorQuery != null) {
                                                }
                                                ArrayList<eugb> arrayList222 = new ArrayList();
                                                while (r5.hasNext()) {
                                                }
                                                while (r0.hasNext()) {
                                                }
                                                eufzVar.copyOnWrite();
                                                eugc eugcVar2222 = (eugc) eufzVar.instance;
                                                eugcVar2222.b |= r3;
                                                eugcVar2222.d = 4;
                                                eufzVar.copyOnWrite();
                                                eugc eugcVar3222 = (eugc) eufzVar.instance;
                                                eugcVar3222.b |= 2;
                                                eugcVar3222.e = 20;
                                                euki eukiVar222 = euhzVar2.b;
                                                eufzVar.copyOnWrite();
                                                eugc eugcVar4222 = (eugc) eufzVar.instance;
                                                eugcVar4222.b |= 4;
                                                eugy eugyVar222 = (eugy) eukiVar222;
                                                eugcVar4222.f = eugyVar222.a;
                                                eufzVar.copyOnWrite();
                                                eugc eugcVar5222 = (eugc) eufzVar.instance;
                                                eugcVar5222.b = 8 | eugcVar5222.b;
                                                eugcVar5222.g = eugyVar222.b;
                                                eufzVar.copyOnWrite();
                                                eugc eugcVar6222 = (eugc) eufzVar.instance;
                                                eugcVar6222.b |= 16;
                                                eugcVar6222.h = false;
                                                eufzVar.copyOnWrite();
                                                eugc eugcVar7222 = (eugc) eufzVar.instance;
                                                eugcVar7222.b |= 32;
                                                eugcVar7222.i = eugyVar222.c;
                                                eufzVar.copyOnWrite();
                                                eugc eugcVar8222 = (eugc) eufzVar.instance;
                                                eugcVar8222.b |= 64;
                                                eugcVar8222.j = false;
                                                evqsVarB = evqs.b;
                                                eujlVarA = ((eugy) eukiVar222).d.a();
                                                obj = ((eugv) eujlVarA).b;
                                                if (obj != null) {
                                                }
                                                eujlVarA.close();
                                                eufzVar.copyOnWrite();
                                                eugc eugcVar9222 = (eugc) eufzVar.instance;
                                                evqsVarB.getClass();
                                                eugcVar9222.b |= 128;
                                                eugcVar9222.k = evqsVarB;
                                                eugcVar = (eugc) eufzVar.build();
                                                if (!eugcVar.equals(euhzVar2.c)) {
                                                }
                                            }
                                        }
                                        euhy.b("account_type", 9, cursorQuery, map, map2, treeSet);
                                        euhy.b("account_name", 10, cursorQuery, map, map2, treeSet);
                                        String string = cursorQuery.getString(cursorQuery.getColumnIndex("mimetype"));
                                        switch (string.hashCode()) {
                                            case -1569536764:
                                                if (string.equals("vnd.android.cursor.item/email_v2")) {
                                                    c = 2;
                                                    break;
                                                } else {
                                                    c = 65535;
                                                    break;
                                                }
                                            case -1079224304:
                                                if (string.equals("vnd.android.cursor.item/name")) {
                                                    c = 0;
                                                    break;
                                                }
                                                break;
                                            case 684173810:
                                                if (string.equals("vnd.android.cursor.item/phone_v2")) {
                                                    c = 3;
                                                    break;
                                                }
                                                break;
                                            case 2034973555:
                                                if (string.equals("vnd.android.cursor.item/nickname")) {
                                                    c = 1;
                                                    break;
                                                }
                                                break;
                                        }
                                        if (c == 0) {
                                            euhy.b("display_name", 2, cursorQuery, map, map2, treeSet);
                                            euhy.b("data1", 1, cursorQuery, map, map2, treeSet);
                                            euhy.b("data2", 3, cursorQuery, map, map2, treeSet);
                                            euhy.b("data3", 4, cursorQuery, map, map2, treeSet);
                                        } else if (c == 1) {
                                            euhy.b("data1", 5, cursorQuery, map, map2, treeSet);
                                        } else if (c == 2) {
                                            euhy.b("data1", 6, cursorQuery, map, map2, treeSet);
                                        } else if (c == 3) {
                                            euhy.b("data1", 7, cursorQuery, map, map2, treeSet);
                                        }
                                        map3 = map;
                                        map4 = map2;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        cursor2 = cursorQuery;
                                        if (cursor2 != null) {
                                            cursor2.close();
                                        }
                                        throw th;
                                    }
                                }
                                obj = ((eugv) eujlVarA).b;
                                if (obj != null) {
                                }
                                eujlVarA.close();
                                eufzVar.copyOnWrite();
                                eugc eugcVar92222 = (eugc) eufzVar.instance;
                                evqsVarB.getClass();
                                eugcVar92222.b |= 128;
                                eugcVar92222.k = evqsVarB;
                                eugcVar = (eugc) eufzVar.build();
                                if (!eugcVar.equals(euhzVar2.c)) {
                                }
                            } catch (Throwable th4) {
                                evqs evqsVar = evqsVarB;
                                try {
                                    try {
                                        eujlVarA.close();
                                        throw th4;
                                    } catch (Throwable th5) {
                                        th4.addSuppressed(th5);
                                        throw th4;
                                    }
                                } catch (IOException unused6) {
                                    evqsVarB = evqsVar;
                                    Log.w("ContactModelManager", "Could not load lightweighTokens model.");
                                    eufzVar.copyOnWrite();
                                    eugc eugcVar922222 = (eugc) eufzVar.instance;
                                    evqsVarB.getClass();
                                    eugcVar922222.b |= 128;
                                    eugcVar922222.k = evqsVarB;
                                    eugcVar = (eugc) eufzVar.build();
                                    if (!eugcVar.equals(euhzVar2.c)) {
                                    }
                                }
                            }
                            map = map3;
                            r3 = z2;
                            z3 = z2;
                            if (cursorQuery != null) {
                            }
                            ArrayList<eugb> arrayList2222 = new ArrayList();
                            while (r5.hasNext()) {
                            }
                            while (r0.hasNext()) {
                            }
                            eufzVar.copyOnWrite();
                            eugc eugcVar22222 = (eugc) eufzVar.instance;
                            eugcVar22222.b |= r3;
                            eugcVar22222.d = 4;
                            eufzVar.copyOnWrite();
                            eugc eugcVar32222 = (eugc) eufzVar.instance;
                            eugcVar32222.b |= 2;
                            eugcVar32222.e = 20;
                            euki eukiVar2222 = euhzVar2.b;
                            eufzVar.copyOnWrite();
                            eugc eugcVar42222 = (eugc) eufzVar.instance;
                            eugcVar42222.b |= 4;
                            eugy eugyVar2222 = (eugy) eukiVar2222;
                            eugcVar42222.f = eugyVar2222.a;
                            eufzVar.copyOnWrite();
                            eugc eugcVar52222 = (eugc) eufzVar.instance;
                            eugcVar52222.b = 8 | eugcVar52222.b;
                            eugcVar52222.g = eugyVar2222.b;
                            eufzVar.copyOnWrite();
                            eugc eugcVar62222 = (eugc) eufzVar.instance;
                            eugcVar62222.b |= 16;
                            eugcVar62222.h = false;
                            eufzVar.copyOnWrite();
                            eugc eugcVar72222 = (eugc) eufzVar.instance;
                            eugcVar72222.b |= 32;
                            eugcVar72222.i = eugyVar2222.c;
                            eufzVar.copyOnWrite();
                            eugc eugcVar82222 = (eugc) eufzVar.instance;
                            eugcVar82222.b |= 64;
                            eugcVar82222.j = false;
                            evqsVarB = evqs.b;
                            eujlVarA = ((eugy) eukiVar2222).d.a();
                        }
                    }), eoscVar.submit(new Callable() { // from class: eukt
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            return null;
                        }
                    })), new ejvr() { // from class: euku
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        /* JADX DEBUG: Multi-variable search result rejected for r17v0, resolved type: E */
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Removed duplicated region for block: B:28:0x0080 A[Catch: all -> 0x0384, TRY_ENTER, TryCatch #4 {all -> 0x0384, blocks: (B:8:0x0036, B:28:0x0080, B:31:0x00b5, B:33:0x00cb), top: B:165:0x0036 }] */
                        @Override // defpackage.ejvr
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final Object apply(Object obj) throws Throwable {
                            eujl eujlVar;
                            Throwable th;
                            eujl eujlVar2;
                            Throwable th2;
                            Throwable th3;
                            Throwable th4;
                            Throwable th5;
                            eugk eugkVar;
                            TextClassifierLibImpl textClassifierLibImpl = this.a;
                            try {
                                eulf eulfVar = textClassifierLibImpl.d;
                                eujl eujlVarA = ((euhb) eulfVar).d.a();
                                try {
                                    try {
                                        eujl eujlVarA2 = ((euhb) eulfVar).g.a();
                                        try {
                                            try {
                                                eujl eujlVarA3 = ((euhb) eulfVar).i.a();
                                                try {
                                                    try {
                                                        eujl eujlVarA4 = ((euhb) eulfVar).j.a();
                                                        try {
                                                            try {
                                                                eujl eujlVarA5 = ((euhb) eulfVar).h.a();
                                                                try {
                                                                    if (!((eugv) eujlVarA).a) {
                                                                        try {
                                                                            if (((eugv) eujlVarA2).a || ((eugv) eujlVarA5).a) {
                                                                                AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) ((eugv) eujlVarA).b;
                                                                                euly eulyVar = (euly) ((eugv) eujlVarA2).b;
                                                                                AssetFileDescriptor assetFileDescriptor2 = (AssetFileDescriptor) ((eugv) eujlVarA5).b;
                                                                                eugc eugcVar = textClassifierLibImpl.e.c;
                                                                                ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) ((eugv) eujlVarA3).b;
                                                                                ParcelFileDescriptor parcelFileDescriptor2 = (ParcelFileDescriptor) ((eugv) eujlVarA4).b;
                                                                                eugg euggVar = textClassifierLibImpl.f.a;
                                                                                if (eulyVar == null) {
                                                                                    eugkVar = null;
                                                                                    eujlVar = eujlVarA;
                                                                                    eujlVar2 = eujlVarA2;
                                                                                } else {
                                                                                    eugh eughVar = (eugh) eugk.a.createBuilder();
                                                                                    ekgb ekgbVarE = eulyVar.e();
                                                                                    int i = ((ekoe) ekgbVarE).c;
                                                                                    int i2 = 0;
                                                                                    while (i2 < i) {
                                                                                        eulx eulxVar = (eulx) ekgbVarE.get(i2);
                                                                                        int i3 = i;
                                                                                        eugi eugiVar = (eugi) eugj.a.createBuilder();
                                                                                        int i4 = i2;
                                                                                        String strE = eulxVar.e();
                                                                                        eugiVar.copyOnWrite();
                                                                                        eujlVar = eujlVarA;
                                                                                        try {
                                                                                            eugj eugjVar = (eugj) eugiVar.instance;
                                                                                            eujlVar2 = eujlVarA2;
                                                                                            try {
                                                                                                eugjVar.b |= 1;
                                                                                                eugjVar.c = strE;
                                                                                                String strB = eulu.b(eulxVar.c());
                                                                                                eugiVar.copyOnWrite();
                                                                                                eugj eugjVar2 = (eugj) eugiVar.instance;
                                                                                                strB.getClass();
                                                                                                eugjVar2.b |= 2;
                                                                                                eugjVar2.d = strB;
                                                                                                String strB2 = eulu.b(eulxVar.a());
                                                                                                eugiVar.copyOnWrite();
                                                                                                eugj eugjVar3 = (eugj) eugiVar.instance;
                                                                                                strB2.getClass();
                                                                                                eugjVar3.b |= 4;
                                                                                                eugjVar3.e = strB2;
                                                                                                if (eulxVar.b() != null) {
                                                                                                    String strB3 = eulu.b(eulxVar.b());
                                                                                                    eugiVar.copyOnWrite();
                                                                                                    eugj eugjVar4 = (eugj) eugiVar.instance;
                                                                                                    strB3.getClass();
                                                                                                    eugjVar4.b |= 8;
                                                                                                    eugjVar4.f = strB3;
                                                                                                }
                                                                                                if (eulxVar.d() != null) {
                                                                                                    String strB4 = eulu.b(eulxVar.d());
                                                                                                    eugiVar.copyOnWrite();
                                                                                                    eugj eugjVar5 = (eugj) eugiVar.instance;
                                                                                                    strB4.getClass();
                                                                                                    eugjVar5.b |= 16;
                                                                                                    eugjVar5.g = strB4;
                                                                                                }
                                                                                                eugj eugjVar6 = (eugj) eugiVar.build();
                                                                                                eughVar.copyOnWrite();
                                                                                                eugk eugkVar2 = (eugk) eughVar.instance;
                                                                                                eugjVar6.getClass();
                                                                                                evtg evtgVar = eugkVar2.c;
                                                                                                if (!evtgVar.c()) {
                                                                                                    eugkVar2.c = evsn.mutableCopy(evtgVar);
                                                                                                }
                                                                                                eugkVar2.c.add(eugjVar6);
                                                                                                i2 = i4 + 1;
                                                                                                i = i3;
                                                                                                eujlVarA = eujlVar;
                                                                                                eujlVarA2 = eujlVar2;
                                                                                            } catch (Throwable th6) {
                                                                                                th = th6;
                                                                                                th5 = th;
                                                                                                eujlVarA5.close();
                                                                                                throw th5;
                                                                                            }
                                                                                        } catch (Throwable th7) {
                                                                                            th = th7;
                                                                                            eujlVar2 = eujlVarA2;
                                                                                            th5 = th;
                                                                                            eujlVarA5.close();
                                                                                            throw th5;
                                                                                        }
                                                                                    }
                                                                                    eujlVar = eujlVarA;
                                                                                    eujlVar2 = eujlVarA2;
                                                                                    if (eulyVar.a() != null) {
                                                                                        String strB5 = eulu.b(eulyVar.a());
                                                                                        eughVar.copyOnWrite();
                                                                                        eugk eugkVar3 = (eugk) eughVar.instance;
                                                                                        strB5.getClass();
                                                                                        eugkVar3.b |= 1;
                                                                                        eugkVar3.d = strB5;
                                                                                    }
                                                                                    if (eulyVar.d() != null) {
                                                                                        String strB6 = eulu.b(eulyVar.d());
                                                                                        eughVar.copyOnWrite();
                                                                                        eugk eugkVar4 = (eugk) eughVar.instance;
                                                                                        strB6.getClass();
                                                                                        eugkVar4.b |= 2;
                                                                                        eugkVar4.e = strB6;
                                                                                    }
                                                                                    if (eulyVar.b() != null) {
                                                                                        String strB7 = eulu.b(eulyVar.b());
                                                                                        eughVar.copyOnWrite();
                                                                                        eugk eugkVar5 = (eugk) eughVar.instance;
                                                                                        strB7.getClass();
                                                                                        eugkVar5.b |= 4;
                                                                                        eugkVar5.f = strB7;
                                                                                    }
                                                                                    if (eulyVar.c() != null) {
                                                                                        String strB8 = eulu.b(eulyVar.c());
                                                                                        eughVar.copyOnWrite();
                                                                                        eugk eugkVar6 = (eugk) eughVar.instance;
                                                                                        strB8.getClass();
                                                                                        eugkVar6.b |= 8;
                                                                                        eugkVar6.g = strB8;
                                                                                    }
                                                                                    eugkVar = (eugk) eughVar.build();
                                                                                }
                                                                                if (assetFileDescriptor == null) {
                                                                                    textClassifierLibImpl.l();
                                                                                } else {
                                                                                    try {
                                                                                        AnnotatorModel annotatorModel = new AnnotatorModel(assetFileDescriptor);
                                                                                        if (eugkVar != null) {
                                                                                            if (!annotatorModel.nativeInitializeKnowledgeEngine(annotatorModel.a, eugkVar.toByteArray())) {
                                                                                                throw new IllegalArgumentException("Couldn't initialize the KG engine");
                                                                                            }
                                                                                        }
                                                                                        if (eugcVar != null) {
                                                                                            if (parcelFileDescriptor != null) {
                                                                                                String string = ((Uri) ecfj.a(parcelFileDescriptor).first).toString();
                                                                                                eizs eizsVar = (eizs) eizu.a.createBuilder();
                                                                                                eizsVar.copyOnWrite();
                                                                                                eizu eizuVar = (eizu) eizsVar.instance;
                                                                                                string.getClass();
                                                                                                eizuVar.b |= 1;
                                                                                                eizuVar.c = string;
                                                                                                eizu eizuVar2 = (eizu) eizsVar.build();
                                                                                                eufz eufzVar = (eufz) eugcVar.toBuilder();
                                                                                                eufzVar.copyOnWrite();
                                                                                                eugc eugcVar2 = (eugc) eufzVar.instance;
                                                                                                eizuVar2.getClass();
                                                                                                eugcVar2.l = eizuVar2;
                                                                                                eugcVar2.b |= 256;
                                                                                                eugcVar = (eugc) eufzVar.build();
                                                                                            }
                                                                                            if (parcelFileDescriptor2 != null) {
                                                                                                String string2 = ((Uri) ecfj.a(parcelFileDescriptor2).first).toString();
                                                                                                eufz eufzVar2 = (eufz) eugcVar.toBuilder();
                                                                                                eufzVar2.copyOnWrite();
                                                                                                eugc eugcVar3 = (eugc) eufzVar2.instance;
                                                                                                string2.getClass();
                                                                                                eugcVar3.b |= 1024;
                                                                                                eugcVar3.m = string2;
                                                                                                eugcVar = (eugc) eufzVar2.build();
                                                                                            }
                                                                                            if (!annotatorModel.nativeInitializeContactEngine(annotatorModel.a, eugcVar.toByteArray())) {
                                                                                                throw new IllegalArgumentException("Couldn't initialize the contact engine");
                                                                                            }
                                                                                        }
                                                                                        if (assetFileDescriptor2 != null && !annotatorModel.nativeInitializePersonNameEngine(annotatorModel.a, assetFileDescriptor2.getParcelFileDescriptor().getFd(), assetFileDescriptor2.getStartOffset(), assetFileDescriptor2.getLength())) {
                                                                                            throw new IllegalArgumentException("Couldn't initialize the person name engine");
                                                                                        }
                                                                                        int iNativeGetVersionWithOffset = AnnotatorModel.nativeGetVersionWithOffset(assetFileDescriptor.getParcelFileDescriptor().getFd(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
                                                                                        String strNativeGetLocalesWithOffset = AnnotatorModel.nativeGetLocalesWithOffset(assetFileDescriptor.getParcelFileDescriptor().getFd(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
                                                                                        textClassifierLibImpl.k.c(annotatorModel);
                                                                                        textClassifierLibImpl.g.writeLock().lock();
                                                                                        try {
                                                                                            textClassifierLibImpl.l();
                                                                                            textClassifierLibImpl.j = annotatorModel;
                                                                                            textClassifierLibImpl.l = new eufx(iNativeGetVersionWithOffset, strNativeGetLocalesWithOffset);
                                                                                            Log.d("TextClassifierLibImpl", a.v(textClassifierLibImpl.l.a, "Loaded annotator model: "));
                                                                                        } finally {
                                                                                            textClassifierLibImpl.g.writeLock().unlock();
                                                                                        }
                                                                                    } catch (IllegalArgumentException e2) {
                                                                                        throw new eujk("Could not load model from ".concat(assetFileDescriptor.toString()), e2);
                                                                                    }
                                                                                }
                                                                                eujlVarA5.close();
                                                                                eujlVarA4.close();
                                                                                eujlVarA3.close();
                                                                                eujlVar2.close();
                                                                                eujlVar.close();
                                                                                return eulb.a;
                                                                            }
                                                                            euhz euhzVar2 = textClassifierLibImpl.e;
                                                                            boolean z = euhzVar2.d;
                                                                            euhzVar2.d = false;
                                                                            if (!z) {
                                                                                eujc eujcVar = textClassifierLibImpl.f;
                                                                                boolean z2 = eujcVar.b;
                                                                                eujcVar.b = false;
                                                                                if (!z2 && !((eugv) eujlVarA3).a && !((eugv) eujlVarA4).a) {
                                                                                    Log.d("TextClassifierLibImpl", "Skipping asynchronous annotator reload. No model change.");
                                                                                    eujlVar = eujlVarA;
                                                                                    eujlVar2 = eujlVarA2;
                                                                                }
                                                                                eujlVarA5.close();
                                                                                eujlVarA4.close();
                                                                                eujlVarA3.close();
                                                                                eujlVar2.close();
                                                                                eujlVar.close();
                                                                                return eulb.a;
                                                                            }
                                                                        } catch (Throwable th8) {
                                                                            th5 = th8;
                                                                            eujlVar = eujlVarA;
                                                                            eujlVar2 = eujlVarA2;
                                                                        }
                                                                    }
                                                                } catch (Throwable th9) {
                                                                    th = th9;
                                                                    eujlVar = eujlVarA;
                                                                }
                                                                try {
                                                                    eujlVarA5.close();
                                                                    throw th5;
                                                                } catch (Throwable th10) {
                                                                    th5.addSuppressed(th10);
                                                                    throw th5;
                                                                }
                                                            } catch (Throwable th11) {
                                                                th = th11;
                                                                th4 = th;
                                                                try {
                                                                    eujlVarA4.close();
                                                                    throw th4;
                                                                } catch (Throwable th12) {
                                                                    th4.addSuppressed(th12);
                                                                    throw th4;
                                                                }
                                                            }
                                                        } catch (Throwable th13) {
                                                            th = th13;
                                                            eujlVar = eujlVarA;
                                                            eujlVar2 = eujlVarA2;
                                                            th4 = th;
                                                            eujlVarA4.close();
                                                            throw th4;
                                                        }
                                                    } catch (Throwable th14) {
                                                        th = th14;
                                                        th3 = th;
                                                        try {
                                                            eujlVarA3.close();
                                                            throw th3;
                                                        } catch (Throwable th15) {
                                                            th3.addSuppressed(th15);
                                                            throw th3;
                                                        }
                                                    }
                                                } catch (Throwable th16) {
                                                    th = th16;
                                                    eujlVar = eujlVarA;
                                                    eujlVar2 = eujlVarA2;
                                                    th3 = th;
                                                    eujlVarA3.close();
                                                    throw th3;
                                                }
                                            } catch (Throwable th17) {
                                                th = th17;
                                                th2 = th;
                                                try {
                                                    eujlVar2.close();
                                                    throw th2;
                                                } catch (Throwable th18) {
                                                    th2.addSuppressed(th18);
                                                    throw th2;
                                                }
                                            }
                                        } catch (Throwable th19) {
                                            th = th19;
                                            eujlVar = eujlVarA;
                                            eujlVar2 = eujlVarA2;
                                            th2 = th;
                                            eujlVar2.close();
                                            throw th2;
                                        }
                                    } catch (Throwable th20) {
                                        th = th20;
                                        th = th;
                                        try {
                                            eujlVar.close();
                                            throw th;
                                        } catch (Throwable th21) {
                                            th.addSuppressed(th21);
                                            throw th;
                                        }
                                    }
                                } catch (Throwable th22) {
                                    th = th22;
                                    eujlVar = eujlVarA;
                                    th = th;
                                    eujlVar.close();
                                    throw th;
                                }
                            } catch (eujk e3) {
                                throw new eujr("Failed to load the native annotator.", e3);
                            }
                        }
                    }, eoscVar);
                    ListenableFuture listenableFutureF2 = eooq.f(listenableFuture, new ejvr() { // from class: eukv
                        /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:41:0x0059 */
                        /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
                        /* JADX DEBUG: Multi-variable search result rejected for r11v8, resolved type: com.google.knowledge.cerebra.sense.textclassifier.tclib.TextClassifierLibImpl */
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r11v12, types: [java.util.concurrent.locks.Lock] */
                        /* JADX WARN: Type inference failed for: r11v2, types: [com.google.knowledge.cerebra.sense.textclassifier.tclib.TextClassifierLibImpl] */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj) {
                            LangIdModel langIdModel;
                            TextClassifierLibImpl textClassifierLibImplWriteLock = this.a;
                            try {
                                eujl eujlVarA = ((euhb) textClassifierLibImplWriteLock.d).e.a();
                                try {
                                    if (((eugv) eujlVarA).a) {
                                        AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) ((eugv) eujlVarA).b;
                                        if (assetFileDescriptor != null) {
                                            try {
                                                langIdModel = new LangIdModel(assetFileDescriptor.getParcelFileDescriptor().getFd(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
                                            } catch (IllegalArgumentException e2) {
                                                throw new eujk("Could not load LangId model from ".concat(assetFileDescriptor.toString()), e2);
                                            }
                                        } else {
                                            langIdModel = null;
                                        }
                                        textClassifierLibImplWriteLock.k.d(langIdModel);
                                        textClassifierLibImplWriteLock.h.writeLock().lock();
                                        try {
                                            if (langIdModel != null) {
                                                textClassifierLibImplWriteLock.n = langIdModel;
                                                textClassifierLibImplWriteLock.o = new eufx(langIdModel.a(), "*");
                                                Log.d("TextClassifierLibImpl", a.v(textClassifierLibImplWriteLock.o.a, "Loaded langID model: "));
                                            } else {
                                                textClassifierLibImplWriteLock.n = null;
                                                textClassifierLibImplWriteLock.o = null;
                                            }
                                            textClassifierLibImplWriteLock = textClassifierLibImplWriteLock.h.writeLock();
                                            textClassifierLibImplWriteLock.unlock();
                                        } catch (Throwable th) {
                                            textClassifierLibImplWriteLock.h.writeLock().unlock();
                                            throw th;
                                        }
                                    } else {
                                        Log.d("TextClassifierLibImpl", "Skipping asynchronous LangId reload. No model change.");
                                    }
                                    eujlVarA.close();
                                    return eulb.a;
                                } finally {
                                }
                            } catch (eujk e3) {
                                throw new eujr("Failed to load the native LangId.", e3);
                            }
                        }
                    }, eoscVar);
                    return eooq.f(eork.f(listenableFutureF, listenableFutureF2, eooq.f(eork.f(listenableFuture, listenableFuture), new ejvr() { // from class: eukw
                        /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj) {
                            euge eugeVar;
                            TextClassifierLibImpl textClassifierLibImpl = this.a;
                            try {
                                eulf eulfVar = textClassifierLibImpl.d;
                                eujl eujlVarA = ((euhb) eulfVar).f.a();
                                try {
                                    eujl eujlVarA2 = ((euhb) eulfVar).k.a();
                                    try {
                                        if (((eugv) eujlVarA).a || ((eugv) eujlVarA2).a) {
                                            AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) ((eugv) eujlVarA).b;
                                            euij euijVar = (euij) ((eugv) eujlVarA2).b;
                                            ActionsSuggestionsModel actionsSuggestionsModel = null;
                                            if (euijVar == null) {
                                                eugeVar = null;
                                            } else {
                                                eugd eugdVar = (eugd) euge.a.createBuilder();
                                                String strB = eugr.b(euijVar.b());
                                                eugdVar.copyOnWrite();
                                                euge eugeVar2 = (euge) eugdVar.instance;
                                                strB.getClass();
                                                eugeVar2.b |= 1;
                                                eugeVar2.c = strB;
                                                String strB2 = eugr.b(euijVar.a());
                                                eugdVar.copyOnWrite();
                                                euge eugeVar3 = (euge) eugdVar.instance;
                                                strB2.getClass();
                                                eugeVar3.b |= 2;
                                                eugeVar3.d = strB2;
                                                eugeVar = (euge) eugdVar.build();
                                            }
                                            if (assetFileDescriptor != null) {
                                                try {
                                                    actionsSuggestionsModel = new ActionsSuggestionsModel(assetFileDescriptor);
                                                    if (eugeVar != null) {
                                                        if (!actionsSuggestionsModel.nativeInitializeConversationIntentDetection(actionsSuggestionsModel.a, eugeVar.toByteArray())) {
                                                            throw new IllegalArgumentException("Couldn't initialize conversation intent detection");
                                                        }
                                                    }
                                                } catch (IllegalArgumentException e2) {
                                                    throw new eujk("Could not load actions model from ".concat(assetFileDescriptor.toString()), e2);
                                                }
                                            }
                                            textClassifierLibImpl.k.b(actionsSuggestionsModel);
                                            textClassifierLibImpl.i.writeLock().lock();
                                            try {
                                                textClassifierLibImpl.k();
                                                if (actionsSuggestionsModel != null) {
                                                    int iNativeGetVersionWithOffset = ActionsSuggestionsModel.nativeGetVersionWithOffset(assetFileDescriptor.getParcelFileDescriptor().getFd(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
                                                    String strNativeGetLocalesWithOffset = ActionsSuggestionsModel.nativeGetLocalesWithOffset(assetFileDescriptor.getParcelFileDescriptor().getFd(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
                                                    textClassifierLibImpl.p = actionsSuggestionsModel;
                                                    textClassifierLibImpl.q = new eufx(iNativeGetVersionWithOffset, strNativeGetLocalesWithOffset);
                                                    Log.d("TextClassifierLibImpl", a.v(textClassifierLibImpl.q.a, "Loaded actions model: "));
                                                }
                                            } finally {
                                                textClassifierLibImpl.i.writeLock().unlock();
                                            }
                                        } else {
                                            Log.d("TextClassifierLibImpl", "Skipping asynchronous actions model reload. No model change.");
                                        }
                                        eujlVarA2.close();
                                        eujlVarA.close();
                                        return eulb.a;
                                    } finally {
                                    }
                                } finally {
                                }
                            } catch (eujk e3) {
                                throw new eujr("Failed to load the native actions model.", e3);
                            }
                        }
                    }, eoscVar), eooq.f(eork.f(listenableFutureF, listenableFutureF2), new ejvr() { // from class: eukx
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj) {
                            AnnotatorModel annotatorModel;
                            TextClassifierLibImpl textClassifierLibImpl = this.a;
                            textClassifierLibImpl.g.writeLock().lock();
                            textClassifierLibImpl.h.readLock().lock();
                            try {
                                LangIdModel langIdModel = textClassifierLibImpl.n;
                                if (langIdModel != null && (annotatorModel = textClassifierLibImpl.j) != null) {
                                    annotatorModel.b = langIdModel;
                                    annotatorModel.nativeSetLangId(annotatorModel.a, langIdModel.a);
                                }
                                textClassifierLibImpl.h.readLock().unlock();
                                textClassifierLibImpl.g.writeLock().unlock();
                                return eulb.a;
                            } catch (Throwable th) {
                                textClassifierLibImpl.h.readLock().unlock();
                                textClassifierLibImpl.g.writeLock().unlock();
                                throw th;
                            }
                        }
                    }, eoscVar)), new ejvr() { // from class: euky
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj) {
                            ekgb ekgbVar = TextClassifierLibImpl.a;
                            return eulb.a;
                        }
                    }, eoscVar);
                } catch (UnsatisfiedLinkError e2) {
                    ListenableFuture listenableFutureH = eork.h(e2);
                    this.x.writeLock().unlock();
                    return listenableFutureH;
                }
            } catch (Throwable th) {
                this.x.writeLock().unlock();
                throw th;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r14v11, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r2v8, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x018e A[Catch: all -> 0x0461, TryCatch #0 {all -> 0x0461, blocks: (B:8:0x0044, B:10:0x0048, B:12:0x0084, B:14:0x0088, B:19:0x00a7, B:21:0x00ca, B:115:0x02e6, B:117:0x0336, B:118:0x034c, B:120:0x0354, B:121:0x0360, B:125:0x0374, B:165:0x0428, B:167:0x042e, B:168:0x0439, B:128:0x0381, B:129:0x038c, B:131:0x0392, B:133:0x039a, B:138:0x03aa, B:139:0x03ae, B:163:0x03fa, B:164:0x03fd, B:143:0x03bc, B:146:0x03c5, B:149:0x03d1, B:151:0x03d4, B:155:0x03dc, B:157:0x03df, B:160:0x03e8, B:161:0x03eb, B:172:0x0457, B:173:0x0460, B:22:0x00d5, B:24:0x00db, B:25:0x00f5, B:27:0x00f8, B:29:0x0104, B:31:0x0108, B:108:0x02c1, B:109:0x02c5, B:111:0x02cb, B:113:0x02d9, B:33:0x0110, B:34:0x011e, B:36:0x012d, B:38:0x013a, B:86:0x021c, B:41:0x0151, B:43:0x0155, B:44:0x0157, B:46:0x015d, B:47:0x015f, B:49:0x016a, B:51:0x016e, B:52:0x0170, B:57:0x017e, B:59:0x018e, B:60:0x0190, B:62:0x019b, B:64:0x01a3, B:66:0x01b4, B:67:0x01b9, B:69:0x01c1, B:71:0x01c9, B:75:0x01de, B:77:0x01e6, B:78:0x01eb, B:80:0x01ef, B:81:0x01f2, B:83:0x01f6, B:85:0x0202, B:72:0x01d1, B:74:0x01d9, B:100:0x02a4, B:88:0x022a, B:89:0x0233, B:91:0x0239, B:93:0x0247, B:95:0x025f, B:96:0x0264, B:98:0x027b, B:99:0x0288, B:102:0x02aa, B:103:0x02b1, B:104:0x02b2, B:106:0x02b8, B:107:0x02bd, B:122:0x036e, B:124:0x0372, B:127:0x037d), top: B:188:0x0044, inners: #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x019b A[Catch: all -> 0x0461, TryCatch #0 {all -> 0x0461, blocks: (B:8:0x0044, B:10:0x0048, B:12:0x0084, B:14:0x0088, B:19:0x00a7, B:21:0x00ca, B:115:0x02e6, B:117:0x0336, B:118:0x034c, B:120:0x0354, B:121:0x0360, B:125:0x0374, B:165:0x0428, B:167:0x042e, B:168:0x0439, B:128:0x0381, B:129:0x038c, B:131:0x0392, B:133:0x039a, B:138:0x03aa, B:139:0x03ae, B:163:0x03fa, B:164:0x03fd, B:143:0x03bc, B:146:0x03c5, B:149:0x03d1, B:151:0x03d4, B:155:0x03dc, B:157:0x03df, B:160:0x03e8, B:161:0x03eb, B:172:0x0457, B:173:0x0460, B:22:0x00d5, B:24:0x00db, B:25:0x00f5, B:27:0x00f8, B:29:0x0104, B:31:0x0108, B:108:0x02c1, B:109:0x02c5, B:111:0x02cb, B:113:0x02d9, B:33:0x0110, B:34:0x011e, B:36:0x012d, B:38:0x013a, B:86:0x021c, B:41:0x0151, B:43:0x0155, B:44:0x0157, B:46:0x015d, B:47:0x015f, B:49:0x016a, B:51:0x016e, B:52:0x0170, B:57:0x017e, B:59:0x018e, B:60:0x0190, B:62:0x019b, B:64:0x01a3, B:66:0x01b4, B:67:0x01b9, B:69:0x01c1, B:71:0x01c9, B:75:0x01de, B:77:0x01e6, B:78:0x01eb, B:80:0x01ef, B:81:0x01f2, B:83:0x01f6, B:85:0x0202, B:72:0x01d1, B:74:0x01d9, B:100:0x02a4, B:88:0x022a, B:89:0x0233, B:91:0x0239, B:93:0x0247, B:95:0x025f, B:96:0x0264, B:98:0x027b, B:99:0x0288, B:102:0x02aa, B:103:0x02b1, B:104:0x02b2, B:106:0x02b8, B:107:0x02bd, B:122:0x036e, B:124:0x0372, B:127:0x037d), top: B:188:0x0044, inners: #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01b4 A[Catch: all -> 0x0461, TryCatch #0 {all -> 0x0461, blocks: (B:8:0x0044, B:10:0x0048, B:12:0x0084, B:14:0x0088, B:19:0x00a7, B:21:0x00ca, B:115:0x02e6, B:117:0x0336, B:118:0x034c, B:120:0x0354, B:121:0x0360, B:125:0x0374, B:165:0x0428, B:167:0x042e, B:168:0x0439, B:128:0x0381, B:129:0x038c, B:131:0x0392, B:133:0x039a, B:138:0x03aa, B:139:0x03ae, B:163:0x03fa, B:164:0x03fd, B:143:0x03bc, B:146:0x03c5, B:149:0x03d1, B:151:0x03d4, B:155:0x03dc, B:157:0x03df, B:160:0x03e8, B:161:0x03eb, B:172:0x0457, B:173:0x0460, B:22:0x00d5, B:24:0x00db, B:25:0x00f5, B:27:0x00f8, B:29:0x0104, B:31:0x0108, B:108:0x02c1, B:109:0x02c5, B:111:0x02cb, B:113:0x02d9, B:33:0x0110, B:34:0x011e, B:36:0x012d, B:38:0x013a, B:86:0x021c, B:41:0x0151, B:43:0x0155, B:44:0x0157, B:46:0x015d, B:47:0x015f, B:49:0x016a, B:51:0x016e, B:52:0x0170, B:57:0x017e, B:59:0x018e, B:60:0x0190, B:62:0x019b, B:64:0x01a3, B:66:0x01b4, B:67:0x01b9, B:69:0x01c1, B:71:0x01c9, B:75:0x01de, B:77:0x01e6, B:78:0x01eb, B:80:0x01ef, B:81:0x01f2, B:83:0x01f6, B:85:0x0202, B:72:0x01d1, B:74:0x01d9, B:100:0x02a4, B:88:0x022a, B:89:0x0233, B:91:0x0239, B:93:0x0247, B:95:0x025f, B:96:0x0264, B:98:0x027b, B:99:0x0288, B:102:0x02aa, B:103:0x02b1, B:104:0x02b2, B:106:0x02b8, B:107:0x02bd, B:122:0x036e, B:124:0x0372, B:127:0x037d), top: B:188:0x0044, inners: #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01c1 A[Catch: all -> 0x0461, TryCatch #0 {all -> 0x0461, blocks: (B:8:0x0044, B:10:0x0048, B:12:0x0084, B:14:0x0088, B:19:0x00a7, B:21:0x00ca, B:115:0x02e6, B:117:0x0336, B:118:0x034c, B:120:0x0354, B:121:0x0360, B:125:0x0374, B:165:0x0428, B:167:0x042e, B:168:0x0439, B:128:0x0381, B:129:0x038c, B:131:0x0392, B:133:0x039a, B:138:0x03aa, B:139:0x03ae, B:163:0x03fa, B:164:0x03fd, B:143:0x03bc, B:146:0x03c5, B:149:0x03d1, B:151:0x03d4, B:155:0x03dc, B:157:0x03df, B:160:0x03e8, B:161:0x03eb, B:172:0x0457, B:173:0x0460, B:22:0x00d5, B:24:0x00db, B:25:0x00f5, B:27:0x00f8, B:29:0x0104, B:31:0x0108, B:108:0x02c1, B:109:0x02c5, B:111:0x02cb, B:113:0x02d9, B:33:0x0110, B:34:0x011e, B:36:0x012d, B:38:0x013a, B:86:0x021c, B:41:0x0151, B:43:0x0155, B:44:0x0157, B:46:0x015d, B:47:0x015f, B:49:0x016a, B:51:0x016e, B:52:0x0170, B:57:0x017e, B:59:0x018e, B:60:0x0190, B:62:0x019b, B:64:0x01a3, B:66:0x01b4, B:67:0x01b9, B:69:0x01c1, B:71:0x01c9, B:75:0x01de, B:77:0x01e6, B:78:0x01eb, B:80:0x01ef, B:81:0x01f2, B:83:0x01f6, B:85:0x0202, B:72:0x01d1, B:74:0x01d9, B:100:0x02a4, B:88:0x022a, B:89:0x0233, B:91:0x0239, B:93:0x0247, B:95:0x025f, B:96:0x0264, B:98:0x027b, B:99:0x0288, B:102:0x02aa, B:103:0x02b1, B:104:0x02b2, B:106:0x02b8, B:107:0x02bd, B:122:0x036e, B:124:0x0372, B:127:0x037d), top: B:188:0x0044, inners: #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01d1 A[Catch: all -> 0x0461, TryCatch #0 {all -> 0x0461, blocks: (B:8:0x0044, B:10:0x0048, B:12:0x0084, B:14:0x0088, B:19:0x00a7, B:21:0x00ca, B:115:0x02e6, B:117:0x0336, B:118:0x034c, B:120:0x0354, B:121:0x0360, B:125:0x0374, B:165:0x0428, B:167:0x042e, B:168:0x0439, B:128:0x0381, B:129:0x038c, B:131:0x0392, B:133:0x039a, B:138:0x03aa, B:139:0x03ae, B:163:0x03fa, B:164:0x03fd, B:143:0x03bc, B:146:0x03c5, B:149:0x03d1, B:151:0x03d4, B:155:0x03dc, B:157:0x03df, B:160:0x03e8, B:161:0x03eb, B:172:0x0457, B:173:0x0460, B:22:0x00d5, B:24:0x00db, B:25:0x00f5, B:27:0x00f8, B:29:0x0104, B:31:0x0108, B:108:0x02c1, B:109:0x02c5, B:111:0x02cb, B:113:0x02d9, B:33:0x0110, B:34:0x011e, B:36:0x012d, B:38:0x013a, B:86:0x021c, B:41:0x0151, B:43:0x0155, B:44:0x0157, B:46:0x015d, B:47:0x015f, B:49:0x016a, B:51:0x016e, B:52:0x0170, B:57:0x017e, B:59:0x018e, B:60:0x0190, B:62:0x019b, B:64:0x01a3, B:66:0x01b4, B:67:0x01b9, B:69:0x01c1, B:71:0x01c9, B:75:0x01de, B:77:0x01e6, B:78:0x01eb, B:80:0x01ef, B:81:0x01f2, B:83:0x01f6, B:85:0x0202, B:72:0x01d1, B:74:0x01d9, B:100:0x02a4, B:88:0x022a, B:89:0x0233, B:91:0x0239, B:93:0x0247, B:95:0x025f, B:96:0x0264, B:98:0x027b, B:99:0x0288, B:102:0x02aa, B:103:0x02b1, B:104:0x02b2, B:106:0x02b8, B:107:0x02bd, B:122:0x036e, B:124:0x0372, B:127:0x037d), top: B:188:0x0044, inners: #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01d9 A[Catch: all -> 0x0461, TryCatch #0 {all -> 0x0461, blocks: (B:8:0x0044, B:10:0x0048, B:12:0x0084, B:14:0x0088, B:19:0x00a7, B:21:0x00ca, B:115:0x02e6, B:117:0x0336, B:118:0x034c, B:120:0x0354, B:121:0x0360, B:125:0x0374, B:165:0x0428, B:167:0x042e, B:168:0x0439, B:128:0x0381, B:129:0x038c, B:131:0x0392, B:133:0x039a, B:138:0x03aa, B:139:0x03ae, B:163:0x03fa, B:164:0x03fd, B:143:0x03bc, B:146:0x03c5, B:149:0x03d1, B:151:0x03d4, B:155:0x03dc, B:157:0x03df, B:160:0x03e8, B:161:0x03eb, B:172:0x0457, B:173:0x0460, B:22:0x00d5, B:24:0x00db, B:25:0x00f5, B:27:0x00f8, B:29:0x0104, B:31:0x0108, B:108:0x02c1, B:109:0x02c5, B:111:0x02cb, B:113:0x02d9, B:33:0x0110, B:34:0x011e, B:36:0x012d, B:38:0x013a, B:86:0x021c, B:41:0x0151, B:43:0x0155, B:44:0x0157, B:46:0x015d, B:47:0x015f, B:49:0x016a, B:51:0x016e, B:52:0x0170, B:57:0x017e, B:59:0x018e, B:60:0x0190, B:62:0x019b, B:64:0x01a3, B:66:0x01b4, B:67:0x01b9, B:69:0x01c1, B:71:0x01c9, B:75:0x01de, B:77:0x01e6, B:78:0x01eb, B:80:0x01ef, B:81:0x01f2, B:83:0x01f6, B:85:0x0202, B:72:0x01d1, B:74:0x01d9, B:100:0x02a4, B:88:0x022a, B:89:0x0233, B:91:0x0239, B:93:0x0247, B:95:0x025f, B:96:0x0264, B:98:0x027b, B:99:0x0288, B:102:0x02aa, B:103:0x02b1, B:104:0x02b2, B:106:0x02b8, B:107:0x02bd, B:122:0x036e, B:124:0x0372, B:127:0x037d), top: B:188:0x0044, inners: #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01e6 A[Catch: all -> 0x0461, TryCatch #0 {all -> 0x0461, blocks: (B:8:0x0044, B:10:0x0048, B:12:0x0084, B:14:0x0088, B:19:0x00a7, B:21:0x00ca, B:115:0x02e6, B:117:0x0336, B:118:0x034c, B:120:0x0354, B:121:0x0360, B:125:0x0374, B:165:0x0428, B:167:0x042e, B:168:0x0439, B:128:0x0381, B:129:0x038c, B:131:0x0392, B:133:0x039a, B:138:0x03aa, B:139:0x03ae, B:163:0x03fa, B:164:0x03fd, B:143:0x03bc, B:146:0x03c5, B:149:0x03d1, B:151:0x03d4, B:155:0x03dc, B:157:0x03df, B:160:0x03e8, B:161:0x03eb, B:172:0x0457, B:173:0x0460, B:22:0x00d5, B:24:0x00db, B:25:0x00f5, B:27:0x00f8, B:29:0x0104, B:31:0x0108, B:108:0x02c1, B:109:0x02c5, B:111:0x02cb, B:113:0x02d9, B:33:0x0110, B:34:0x011e, B:36:0x012d, B:38:0x013a, B:86:0x021c, B:41:0x0151, B:43:0x0155, B:44:0x0157, B:46:0x015d, B:47:0x015f, B:49:0x016a, B:51:0x016e, B:52:0x0170, B:57:0x017e, B:59:0x018e, B:60:0x0190, B:62:0x019b, B:64:0x01a3, B:66:0x01b4, B:67:0x01b9, B:69:0x01c1, B:71:0x01c9, B:75:0x01de, B:77:0x01e6, B:78:0x01eb, B:80:0x01ef, B:81:0x01f2, B:83:0x01f6, B:85:0x0202, B:72:0x01d1, B:74:0x01d9, B:100:0x02a4, B:88:0x022a, B:89:0x0233, B:91:0x0239, B:93:0x0247, B:95:0x025f, B:96:0x0264, B:98:0x027b, B:99:0x0288, B:102:0x02aa, B:103:0x02b1, B:104:0x02b2, B:106:0x02b8, B:107:0x02bd, B:122:0x036e, B:124:0x0372, B:127:0x037d), top: B:188:0x0044, inners: #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01ef A[Catch: all -> 0x0461, TryCatch #0 {all -> 0x0461, blocks: (B:8:0x0044, B:10:0x0048, B:12:0x0084, B:14:0x0088, B:19:0x00a7, B:21:0x00ca, B:115:0x02e6, B:117:0x0336, B:118:0x034c, B:120:0x0354, B:121:0x0360, B:125:0x0374, B:165:0x0428, B:167:0x042e, B:168:0x0439, B:128:0x0381, B:129:0x038c, B:131:0x0392, B:133:0x039a, B:138:0x03aa, B:139:0x03ae, B:163:0x03fa, B:164:0x03fd, B:143:0x03bc, B:146:0x03c5, B:149:0x03d1, B:151:0x03d4, B:155:0x03dc, B:157:0x03df, B:160:0x03e8, B:161:0x03eb, B:172:0x0457, B:173:0x0460, B:22:0x00d5, B:24:0x00db, B:25:0x00f5, B:27:0x00f8, B:29:0x0104, B:31:0x0108, B:108:0x02c1, B:109:0x02c5, B:111:0x02cb, B:113:0x02d9, B:33:0x0110, B:34:0x011e, B:36:0x012d, B:38:0x013a, B:86:0x021c, B:41:0x0151, B:43:0x0155, B:44:0x0157, B:46:0x015d, B:47:0x015f, B:49:0x016a, B:51:0x016e, B:52:0x0170, B:57:0x017e, B:59:0x018e, B:60:0x0190, B:62:0x019b, B:64:0x01a3, B:66:0x01b4, B:67:0x01b9, B:69:0x01c1, B:71:0x01c9, B:75:0x01de, B:77:0x01e6, B:78:0x01eb, B:80:0x01ef, B:81:0x01f2, B:83:0x01f6, B:85:0x0202, B:72:0x01d1, B:74:0x01d9, B:100:0x02a4, B:88:0x022a, B:89:0x0233, B:91:0x0239, B:93:0x0247, B:95:0x025f, B:96:0x0264, B:98:0x027b, B:99:0x0288, B:102:0x02aa, B:103:0x02b1, B:104:0x02b2, B:106:0x02b8, B:107:0x02bd, B:122:0x036e, B:124:0x0372, B:127:0x037d), top: B:188:0x0044, inners: #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01f6 A[Catch: all -> 0x0461, TryCatch #0 {all -> 0x0461, blocks: (B:8:0x0044, B:10:0x0048, B:12:0x0084, B:14:0x0088, B:19:0x00a7, B:21:0x00ca, B:115:0x02e6, B:117:0x0336, B:118:0x034c, B:120:0x0354, B:121:0x0360, B:125:0x0374, B:165:0x0428, B:167:0x042e, B:168:0x0439, B:128:0x0381, B:129:0x038c, B:131:0x0392, B:133:0x039a, B:138:0x03aa, B:139:0x03ae, B:163:0x03fa, B:164:0x03fd, B:143:0x03bc, B:146:0x03c5, B:149:0x03d1, B:151:0x03d4, B:155:0x03dc, B:157:0x03df, B:160:0x03e8, B:161:0x03eb, B:172:0x0457, B:173:0x0460, B:22:0x00d5, B:24:0x00db, B:25:0x00f5, B:27:0x00f8, B:29:0x0104, B:31:0x0108, B:108:0x02c1, B:109:0x02c5, B:111:0x02cb, B:113:0x02d9, B:33:0x0110, B:34:0x011e, B:36:0x012d, B:38:0x013a, B:86:0x021c, B:41:0x0151, B:43:0x0155, B:44:0x0157, B:46:0x015d, B:47:0x015f, B:49:0x016a, B:51:0x016e, B:52:0x0170, B:57:0x017e, B:59:0x018e, B:60:0x0190, B:62:0x019b, B:64:0x01a3, B:66:0x01b4, B:67:0x01b9, B:69:0x01c1, B:71:0x01c9, B:75:0x01de, B:77:0x01e6, B:78:0x01eb, B:80:0x01ef, B:81:0x01f2, B:83:0x01f6, B:85:0x0202, B:72:0x01d1, B:74:0x01d9, B:100:0x02a4, B:88:0x022a, B:89:0x0233, B:91:0x0239, B:93:0x0247, B:95:0x025f, B:96:0x0264, B:98:0x027b, B:99:0x0288, B:102:0x02aa, B:103:0x02b1, B:104:0x02b2, B:106:0x02b8, B:107:0x02bd, B:122:0x036e, B:124:0x0372, B:127:0x037d), top: B:188:0x0044, inners: #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0201  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final eukb i(eujw eujwVar) {
        AnnotatorModel.ClassificationResult[] classificationResultArrNativeClassifyText;
        int i;
        int i2;
        ekgb ekgbVarB;
        ekgb ekgbVar;
        int i3;
        boolean z;
        dbcb dbcbVar;
        int i4;
        int i5;
        Intent intent;
        Bundle bundle;
        int length;
        lcb lcbVar;
        ejwi ejwiVarJ;
        if (r) {
            Log.d("TextClassifierLibImpl", "classifyText in PID " + Process.myPid());
        }
        euka eukaVar = eujwVar.a;
        try {
            ((eooi) this.c).q();
            o();
            CharSequence charSequence = eukaVar.a;
            lah lahVar = eukaVar.d;
            ReadWriteLock readWriteLock = this.g;
            String string = charSequence.toString();
            String strN = n(lahVar);
            long jCurrentTimeMillis = System.currentTimeMillis();
            readWriteLock.readLock().lock();
            try {
                AnnotatorModel annotatorModel = this.j;
                if (annotatorModel != null) {
                    int i6 = eukaVar.b;
                    int i7 = eukaVar.c;
                    String id = TimeZone.getDefault().getID();
                    String strB = this.v.b(string);
                    int i8 = eukj.SMART.c;
                    lah lahVar2 = lah.a;
                    AnnotatorModel.ClassificationOptions classificationOptions = new AnnotatorModel.ClassificationOptions(jCurrentTimeMillis, id, strN, strB, i8, lah.d(LocaleList.getDefault()).e());
                    Context context = this.u;
                    classificationResultArrNativeClassifyText = annotatorModel.nativeClassifyText(annotatorModel.a, string, i6, i7, classificationOptions, context, eufr.a(context));
                } else {
                    classificationResultArrNativeClassifyText = null;
                }
                if (this.j == null && ((euhb) this.d).a) {
                    this.g.readLock().unlock();
                    return eukc.a(this.u).a.a(eukaVar);
                }
                int i9 = eukaVar.b;
                int i10 = eukaVar.c;
                ArrayList arrayList = new ArrayList();
                csq csqVar = new csq();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                String strSubstring = string.substring(i9, i10);
                if (classificationResultArrNativeClassifyText == null) {
                    Log.e("TextClassifierLibImpl", "[classifyText] nativeClassifier.classifyText returns null!");
                    i2 = i10;
                    i = 0;
                } else {
                    i = 0;
                    for (AnnotatorModel.ClassificationResult classificationResult : classificationResultArrNativeClassifyText) {
                        String str = classificationResult.a;
                        arrayList.add(str);
                        csqVar.put(str, Float.valueOf(classificationResult.b));
                        arrayList2.add(m(classificationResult, i9, i10));
                    }
                    if (classificationResultArrNativeClassifyText.length > 0) {
                        AnnotatorModel.ClassificationResult classificationResult2 = classificationResultArrNativeClassifyText[0];
                        if ("entity".equals(classificationResult2.a)) {
                            byte[] bArr = classificationResult2.d;
                            if (bArr == null) {
                                int i11 = ekgb.d;
                                ekgbVarB = ekoe.a;
                                i2 = i10;
                            } else {
                                try {
                                    evrr evrrVar = evrr.a;
                                    evuq evuqVar = evuq.a;
                                    eugm eugmVar = (eugm) evsn.parseFrom(eugm.a, bArr, evrr.a);
                                    int i12 = ekgb.d;
                                    ekfw ekfwVar = new ekfw();
                                    if (eugmVar.d.isEmpty()) {
                                        ekgb ekgbVarA = eulu.a(eugmVar);
                                        int i13 = ((ekoe) ekgbVarA).c;
                                        int i14 = 0;
                                        while (i14 < i13) {
                                            dbbu dbbuVar = (dbbu) ekgbVarA.get(i14);
                                            if (dbbuVar.b.isEmpty()) {
                                                ekgbVar = ekgbVarA;
                                                i3 = i10;
                                                i4 = i13;
                                            } else {
                                                dbby dbbyVar = dbbuVar.c;
                                                if (dbbyVar == null) {
                                                    dbbyVar = dbby.a;
                                                }
                                                ekgbVar = ekgbVarA;
                                                dbcb dbcbVar2 = dbbyVar.f;
                                                if (dbcbVar2 == null) {
                                                    dbcbVar2 = dbcb.a;
                                                }
                                                i3 = i10;
                                                if (dbca.a(dbcbVar2.b) == 2) {
                                                    z = true;
                                                    ejwl.a(z);
                                                    ejwl.a(dbbyVar.b.isEmpty());
                                                    dbcbVar = dbbyVar.f;
                                                    if (dbcbVar == null) {
                                                        dbcbVar = dbcb.a;
                                                    }
                                                    i4 = i13;
                                                    Intent intentA = eulv.a(dbcbVar.b == 1 ? (String) dbcbVar.c : "");
                                                    intentA.setFlags(VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES);
                                                    if (!dbbyVar.e.isEmpty()) {
                                                        intentA.setAction(dbbyVar.e);
                                                    }
                                                    if (!dbbyVar.c.isEmpty() && !dbbyVar.d.isEmpty()) {
                                                        intentA.setClassName(dbbyVar.c, dbbyVar.d);
                                                    } else if (!dbbyVar.c.isEmpty()) {
                                                        intentA.setPackage(dbbyVar.c);
                                                    }
                                                    if (!dbbyVar.g.isEmpty()) {
                                                        intentA.setType(dbbyVar.g);
                                                    }
                                                    i5 = dbbyVar.h;
                                                    if (i5 != 0) {
                                                        intentA.setFlags(i5);
                                                    }
                                                    if (!dbbyVar.i) {
                                                        intentA = Intent.createChooser(intentA, null);
                                                        intentA.setFlags(VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES);
                                                    }
                                                    Intent intent2 = intentA;
                                                    String str2 = dbbuVar.b;
                                                    ekfwVar.h(new eufu(str2, null, str2, null, intent2, intent2.hashCode()));
                                                } else {
                                                    dbcb dbcbVar3 = dbbyVar.f;
                                                    if (dbcbVar3 == null) {
                                                        dbcbVar3 = dbcb.a;
                                                    }
                                                    if (dbca.a(dbcbVar3.b) == 1) {
                                                        z = true;
                                                        ejwl.a(z);
                                                        ejwl.a(dbbyVar.b.isEmpty());
                                                        dbcbVar = dbbyVar.f;
                                                        if (dbcbVar == null) {
                                                        }
                                                        i4 = i13;
                                                        Intent intentA2 = eulv.a(dbcbVar.b == 1 ? (String) dbcbVar.c : "");
                                                        intentA2.setFlags(VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES);
                                                        if (!dbbyVar.e.isEmpty()) {
                                                        }
                                                        if (!dbbyVar.c.isEmpty()) {
                                                            if (!dbbyVar.c.isEmpty()) {
                                                            }
                                                            if (!dbbyVar.g.isEmpty()) {
                                                            }
                                                            i5 = dbbyVar.h;
                                                            if (i5 != 0) {
                                                            }
                                                            if (!dbbyVar.i) {
                                                            }
                                                            Intent intent22 = intentA2;
                                                            String str22 = dbbuVar.b;
                                                            ekfwVar.h(new eufu(str22, null, str22, null, intent22, intent22.hashCode()));
                                                        }
                                                    } else {
                                                        z = false;
                                                        ejwl.a(z);
                                                        ejwl.a(dbbyVar.b.isEmpty());
                                                        dbcbVar = dbbyVar.f;
                                                        if (dbcbVar == null) {
                                                        }
                                                        i4 = i13;
                                                        Intent intentA22 = eulv.a(dbcbVar.b == 1 ? (String) dbcbVar.c : "");
                                                        intentA22.setFlags(VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES);
                                                        if (!dbbyVar.e.isEmpty()) {
                                                        }
                                                        if (!dbbyVar.c.isEmpty()) {
                                                        }
                                                    }
                                                }
                                            }
                                            i14++;
                                            ekgbVarA = ekgbVar;
                                            i10 = i3;
                                            i13 = i4;
                                        }
                                        i2 = i10;
                                    } else {
                                        i2 = i10;
                                        for (exik exikVar : eugmVar.d) {
                                            if (!exikVar.f.isEmpty()) {
                                                Intent intentA3 = eulv.a(exikVar.d);
                                                intentA3.setFlags(524288);
                                                intentA3.setAction("android.intent.action.VIEW");
                                                if (!exikVar.c.isEmpty()) {
                                                    intentA3.setPackage(exikVar.c);
                                                }
                                                Optional optionalFindFirst = Collection.EL.stream(new evsz(exikVar.e, exik.a)).findFirst();
                                                if (optionalFindFirst.isPresent()) {
                                                    intentA3.putExtra("deeplink-action-intent", ((exih) optionalFindFirst.get()).o);
                                                }
                                                String str3 = exikVar.f;
                                                ekfwVar.h(new eufu(str3, null, str3, null, intentA3, intentA3.hashCode()));
                                            }
                                        }
                                    }
                                    ekgbVarB = ekfwVar.g();
                                } catch (evtj e) {
                                    throw new IllegalStateException("Invalid model data.", e);
                                }
                            }
                        } else {
                            i2 = i10;
                            RemoteActionTemplate[] remoteActionTemplateArr = classificationResult2.q;
                            if (remoteActionTemplateArr == null) {
                                int i15 = ekgb.d;
                                ekgbVarB = ekoe.a;
                            } else {
                                ekgbVarB = eufv.b(remoteActionTemplateArr);
                            }
                        }
                        ekqh it = ekgbVarB.iterator();
                        while (it.hasNext()) {
                            euft euftVarB = ((eufu) it.next()).b(this.u);
                            if (euftVarB != null) {
                                arrayList3.add(euftVarB.b);
                                arrayList4.add(euftVarB.a);
                            }
                        }
                    } else {
                        i2 = i10;
                    }
                }
                eujz eujzVar = new eujz();
                eujzVar.d(strSubstring);
                Context context2 = this.u;
                ekgb ekgbVarS = ekgb.s(ejwi.i(this.l), this.v.a());
                int i16 = eufy.a;
                string.getClass();
                ekgbVarS.getClass();
                Integer numValueOf = Integer.valueOf(i9);
                Integer numValueOf2 = Integer.valueOf(i2);
                String packageName = context2.getPackageName();
                Object[] objArr = new Object[4];
                objArr[i] = string;
                objArr[1] = numValueOf;
                objArr[2] = numValueOf2;
                objArr[3] = packageName;
                eujzVar.a = eufy.a(Arrays.hashCode(objArr), ekgbVarS);
                int size = arrayList.size();
                for (int i17 = i; i17 < size; i17++) {
                    String str4 = (String) arrayList.get(i17);
                    eujzVar.c(str4, ((Float) csqVar.get(str4)).floatValue());
                }
                int size2 = arrayList3.size();
                for (int i18 = i; i18 < size2; i18++) {
                    eujzVar.b((RemoteActionCompat) arrayList3.get(i18));
                }
                Bundle bundle2 = new Bundle();
                ReadWriteLock readWriteLock2 = this.h;
                readWriteLock2.readLock().lock();
                try {
                    LangIdModel langIdModel = this.n;
                    if (langIdModel == null) {
                        ejwiVarJ = ejud.a;
                        readWriteLock2.readLock().unlock();
                    } else {
                        int iA = langIdModel.a();
                        readWriteLock2.readLock().unlock();
                        Iterator it2 = arrayList4.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                intent = null;
                                break;
                            }
                            intent = (Intent) it2.next();
                            if (intent != null && "android.intent.action.TRANSLATE".equals(intent.getAction())) {
                                break;
                            }
                        }
                        if (intent == null) {
                            ejwiVarJ = ejud.a;
                        } else {
                            Bundle bundleExtra = intent.getBundleExtra("android.view.textclassifier.extra.FROM_TEXT_CLASSIFIER");
                            if (bundleExtra != null && (bundle = bundleExtra.getBundle("text-languages")) != null) {
                                String[] stringArray = bundle.getStringArray("entity-type");
                                float[] floatArray = bundle.getFloatArray("score");
                                if (stringArray == null || floatArray == null || (length = stringArray.length) == 0 || length != floatArray.length) {
                                    lcbVar = null;
                                } else {
                                    int i19 = i;
                                    for (int i20 = 1; i20 < stringArray.length; i20++) {
                                        if (floatArray[i19] < floatArray[i20]) {
                                            i19 = i20;
                                        }
                                    }
                                    lcbVar = new lcb(stringArray[i19], Float.valueOf(floatArray[i19]));
                                }
                                if (lcbVar == null) {
                                    ejwiVarJ = ejud.a;
                                } else {
                                    String str5 = (String) lcbVar.a;
                                    float fFloatValue = ((Float) lcbVar.b).floatValue();
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putString("entity-type", str5);
                                    bundle3.putFloat("score", fFloatValue);
                                    bundle3.putInt("model-version", iA);
                                    bundle3.putString("model-name", a.g(iA, "langId_v"));
                                    ejwiVarJ = ejwi.j(bundle3);
                                }
                            }
                        }
                    }
                    if (ejwiVarJ.g()) {
                        bundle2.putBundle("foreign-language", (Bundle) ejwiVarJ.c());
                    }
                    eujb.a(arrayList2, bundle2);
                    bundle2.putParcelableArrayList("actions-intents", new ArrayList<>(arrayList4));
                    eujzVar.b = bundle2;
                    return eujzVar.a();
                } catch (Throwable th) {
                    this.h.readLock().unlock();
                    throw th;
                }
            } finally {
                this.g.readLock().unlock();
            }
        } catch (InterruptedException | CancellationException | ExecutionException e2) {
            if (!((euhb) this.d).a) {
                throw new IllegalStateException("Failed to initialize.", e2);
            }
            Log.w("TextClassifierLibImpl", "Failed to initialize, using the fallback.");
            return eukc.a(this.u).a.a(eukaVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eulj j(euli euliVar) {
        if (r) {
            Log.d("TextClassifierLibImpl", "detectLanguage in PID " + Process.myPid());
        }
        euliVar.getClass();
        try {
            ((eooi) this.c).q();
            o();
            String string = euliVar.a().toString();
            euhd euhdVar = new euhd();
            ReadWriteLock readWriteLock = this.h;
            readWriteLock.readLock().lock();
            try {
                LangIdModel langIdModel = this.n;
                if (langIdModel != null) {
                    for (LangIdModel.LanguageResult languageResult : langIdModel.nativeDetectLanguages(langIdModel.a, string)) {
                        Locale locale = new Locale(languageResult.a);
                        float f = languageResult.b;
                        if (euhdVar.a == null) {
                            int i = ekgb.d;
                            euhdVar.a = new ekfw();
                        }
                        euhdVar.a.h(new euhf(locale, f));
                    }
                }
                eulj euljVarA = euhdVar.a();
                readWriteLock.readLock().unlock();
                return euljVarA;
            } catch (Throwable th) {
                this.h.readLock().unlock();
                throw th;
            }
        } catch (InterruptedException | CancellationException | ExecutionException e) {
            if (!((euhb) this.d).a) {
                throw new IllegalStateException("Failed to initialize.", e);
            }
            Log.w("TextClassifierLibImpl", "Failed to initialize, using the fallback.");
            return new euhd().a();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k() {
        this.i.writeLock().lock();
        try {
            ActionsSuggestionsModel actionsSuggestionsModel = this.p;
            if (actionsSuggestionsModel != null) {
                actionsSuggestionsModel.close();
                this.p = null;
                this.q = null;
            }
        } finally {
            this.i.writeLock().unlock();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void l() {
        this.g.writeLock().lock();
        try {
            AnnotatorModel annotatorModel = this.j;
            if (annotatorModel != null) {
                annotatorModel.close();
                this.j = null;
                this.l = null;
            }
        } finally {
            this.g.writeLock().unlock();
        }
    }
}
