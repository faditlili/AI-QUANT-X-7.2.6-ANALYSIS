package com.chaquo.python;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes12.dex */
abstract class PyIterator<T> implements Iterator<T> {
    private boolean hasNextElem = true;
    private PyObject iter;
    private PyObject nextElem;

    protected abstract T makeNext(PyObject pyObject);

    public PyIterator(MethodCache methods) {
        this.iter = methods.get("__iter__").call(new Object[0]);
        updateNext();
    }

    protected void updateNext() {
        try {
            this.nextElem = this.iter.callAttr("__next__", new Object[0]);
        } catch (PyException e) {
            if (e.getMessage().startsWith("StopIteration:")) {
                this.hasNextElem = false;
                this.nextElem = null;
                return;
            }
            throw e;
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.hasNextElem;
    }

    @Override // java.util.Iterator
    public T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        T result = makeNext(this.nextElem);
        updateNext();
        return result;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Python does not support removing from a container while iterating over it");
    }
}
