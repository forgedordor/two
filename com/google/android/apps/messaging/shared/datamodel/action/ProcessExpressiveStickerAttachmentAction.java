package com.google.android.apps.messaging.shared.datamodel.action;

import android.content.Context;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.apps.messaging.shared.datamodel.action.common.Action;
import com.google.android.apps.messaging.shared.datamodel.data.message.part.MessagePartCoreData;
import defpackage.axwr;
import defpackage.axws;
import defpackage.btct;
import defpackage.btdu;
import defpackage.btec;
import defpackage.bted;
import defpackage.btee;
import defpackage.bwwc;
import defpackage.bwwd;
import defpackage.ccze;
import defpackage.cogw;
import defpackage.cqaz;
import defpackage.cqbd;
import defpackage.cqce;
import defpackage.cqmr;
import defpackage.dcnf;
import defpackage.eieu;
import defpackage.eiiy;
import defpackage.elgm;
import defpackage.fcsu;
import j$.util.Collection;
import j$.util.function.Function$CC;
import j$.util.stream.Collectors;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ProcessExpressiveStickerAttachmentAction extends Action<Void> implements Parcelable {
    private final Context b;
    private final fcsu c;
    private final cogw d;
    private final MessagePartCoreData e;
    private static final cqce a = cqce.g("Bugle", "ProcessExpressiveStickerAttachmentAction");
    public static final Parcelable.Creator<Action<Void>> CREATOR = new axwr();

    /* compiled from: PG */
    public interface a {
        axws hV();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ProcessExpressiveStickerAttachmentAction(Context context, fcsu fcsuVar, cogw cogwVar, Parcel parcel) {
        super(parcel, elgm.PROCESS_EXPRESSIVE_STICKER_ATTACHMENT_ACTION);
        this.b = context;
        this.c = fcsuVar;
        this.d = cogwVar;
        this.e = (MessagePartCoreData) this.v.h("part_key");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.messaging.shared.datamodel.action.common.Action
    public final eieu a() {
        return eiiy.k("ProcessExpressiveStickerAttachmentAction");
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION, THROW, IF] complete} */
    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 3, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0087  */
    @Override // com.google.android.apps.messaging.shared.datamodel.action.common.Action
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ Object b() throws IOException {
        InputStream inputStreamOpenInputStream;
        Uri uriFromFile;
        MessagePartCoreData messagePartCoreData = this.e;
        Uri uriT = messagePartCoreData.t();
        uriT.getClass();
        Context context = this.b;
        File file = new File(context.getFilesDir(), "recent_expressive_stickers/".concat(String.valueOf(messagePartCoreData.T())));
        if (cqmr.i(file)) {
            try {
                inputStreamOpenInputStream = context.getContentResolver().openInputStream(uriT);
            } catch (IOException e) {
                a.o("Error copying expressive sticker file.", e);
            }
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    if (inputStreamOpenInputStream == null) {
                        throw new IOException("inputStream == null");
                    }
                    dcnf.c(inputStreamOpenInputStream, fileOutputStream);
                    fileOutputStream.close();
                    inputStreamOpenInputStream.close();
                    uriFromFile = Uri.fromFile(file);
                    if (uriFromFile != null) {
                        MessagePartCoreData messagePartCoreData2 = this.e;
                        String strT = messagePartCoreData2.T();
                        strT.getClass();
                        String strR = messagePartCoreData2.R();
                        strR.getClass();
                        btct btctVarA = bwwd.a(strT, uriFromFile, strR, messagePartCoreData2.c(), messagePartCoreData2.b(), this.d.f().toEpochMilli());
                        fcsu fcsuVar = this.c;
                        ((bwwc) fcsuVar.b()).b(btctVarA);
                        eieu eieuVarK = eiiy.k("RecentExpressiveStickerDatabaseOperations#getObsoleteRecentExpressiveStickers");
                        try {
                            final List listA = bwwc.a(String.valueOf(ccze.I.e()) + ", 1000");
                            eieuVarK.close();
                            if (!listA.isEmpty()) {
                                Iterator it = listA.iterator();
                                while (it.hasNext()) {
                                    String path = ((btct) it.next()).k().getPath();
                                    if (path == null) {
                                        a.r("Cannot delete sticker file with null uriPath.");
                                    } else {
                                        File file2 = new File(path);
                                        if (file2.exists() && !file2.delete()) {
                                            cqbd cqbdVarB = a.b();
                                            cqbdVarB.I("Failed to delete file");
                                            cqbdVarB.I(file2);
                                            cqbdVarB.r();
                                        }
                                    }
                                }
                                eieuVarK = eiiy.k("RecentExpressiveStickerDatabaseOperations#deleteRecentExpressiveStickers");
                                try {
                                    cqaz.h();
                                    String[] strArr = btee.a;
                                    btdu btduVar = new btdu();
                                    btduVar.f("RecentExpressiveStickerDatabaseOperations#deleteRecentExpressiveStickers");
                                    btduVar.b = new btec((bted) new Function() { // from class: bwwb
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Function
                                        /* renamed from: andThen */
                                        public final /* synthetic */ Function mo536andThen(Function function) {
                                            return Function$CC.$default$andThen(this, function);
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Function
                                        public final Object apply(Object obj) {
                                            bted btedVar = (bted) obj;
                                            btedVar.ap(new dqpm("recent_expressive_stickers.name", 3, bted.as((Iterable) Collection.EL.stream(listA).map(new Function() { // from class: bwvz
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                /* renamed from: andThen */
                                                public final /* synthetic */ Function mo536andThen(Function function) {
                                                    return Function$CC.$default$andThen(this, function);
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                public final Object apply(Object obj2) {
                                                    return ((btct) obj2).m();
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                public final /* synthetic */ Function compose(Function function) {
                                                    return Function$CC.$default$compose(this, function);
                                                }
                                            }).collect(Collectors.toCollection(new Supplier() { // from class: bwwa
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Supplier
                                                public final Object get() {
                                                    return new ArrayList();
                                                }
                                            }))), false));
                                            return btedVar;
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        public final /* synthetic */ Function compose(Function function) {
                                            return Function$CC.$default$compose(this, function);
                                        }
                                    }.apply(new bted()));
                                    int iD = btduVar.d();
                                    eieuVarK.close();
                                    if (iD != listA.size()) {
                                        cqbd cqbdVarE = a.e();
                                        cqbdVarE.I("# of deleted recent expressive stickers does not match # of items to delete, expected");
                                        cqbdVarE.L("obsoleteRecentItems", listA);
                                        cqbdVarE.I("but got");
                                        cqbdVarE.G(iD);
                                        cqbdVarE.r();
                                    }
                                } finally {
                                }
                            }
                        } finally {
                        }
                    }
                    return null;
                } finally {
                }
            } finally {
            }
        } else {
            cqbd cqbdVarB2 = a.b();
            cqbdVarB2.I("Failed to create directories for");
            cqbdVarB2.I(file);
            cqbdVarB2.r();
        }
        uriFromFile = null;
        if (uriFromFile != null) {
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.messaging.shared.datamodel.action.common.Action
    public final String c() {
        return "Bugle.DataModel.Action.ProcessExpressiveStickerAttachmentAction.ExecuteAction.Latency";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C(parcel, i);
    }

    public ProcessExpressiveStickerAttachmentAction(Context context, fcsu fcsuVar, cogw cogwVar, MessagePartCoreData messagePartCoreData) {
        super(elgm.PROCESS_EXPRESSIVE_STICKER_ATTACHMENT_ACTION);
        this.b = context;
        this.c = fcsuVar;
        this.d = cogwVar;
        this.e = messagePartCoreData;
        this.v.t("part_key", messagePartCoreData);
    }
}
