package com.google.knowledge.cerebra.sense.textclassifier.lib3;

import defpackage.eugn;
import defpackage.eugo;
import java.io.Closeable;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class DocumentsAnnotatorModel implements Closeable {
    private final AtomicBoolean a = new AtomicBoolean(false);
    private long b;

    /* compiled from: PG */
    public static final class DocumentsAnnotatorRequest {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public TextBlock[] getTextBlocks() {
            throw null;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String getType() {
            throw null;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public boolean getVerifyCheckSums() {
            throw null;
        }
    }

    /* compiled from: PG */
    public static final class DocumentsAnnotatorResponse {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public float getConfidenceScore() {
            throw null;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public byte[] getSerializedDocumentData() {
            throw null;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String getType() {
            throw null;
        }
    }

    /* compiled from: PG */
    public static final class TextBlock {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public eugn[] getLines() {
            throw null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        eugo.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public DocumentsAnnotatorModel() {
        long jNativeNewDocumentsAnnotator = nativeNewDocumentsAnnotator();
        this.b = jNativeNewDocumentsAnnotator;
        if (jNativeNewDocumentsAnnotator == 0) {
            throw new IllegalArgumentException("Couldn't initialize Documents annotator.");
        }
    }

    private native void nativeCloseDocumentsAnnotator(long j);

    private static native long nativeNewDocumentsAnnotator();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.a.compareAndSet(false, true)) {
            nativeCloseDocumentsAnnotator(this.b);
            this.b = 0L;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final void finalize() throws Throwable {
        try {
            close();
        } finally {
            super.finalize();
        }
    }
}
