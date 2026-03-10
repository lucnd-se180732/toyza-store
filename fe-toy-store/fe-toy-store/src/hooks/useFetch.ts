import { useState, useEffect, useCallback } from 'react';
import axios from 'axios';
import type { AxiosRequestConfig } from 'axios';

interface UseFetchState<T> {
  data: T | null;
  isLoading: boolean;
  error: string | null;
}

export function useFetch<T>(url: string | null, config?: AxiosRequestConfig) {
  const [state, setState] = useState<UseFetchState<T>>({
    data: null,
    isLoading: false,
    error: null,
  });

  const fetch = useCallback(async () => {
    if (!url) return;
    setState((s) => ({ ...s, isLoading: true, error: null }));
    try {
      const res = await axios.get<T>(url, config);
      setState({ data: res.data, isLoading: false, error: null });
    } catch (err: any) {
      setState({
        data: null,
        isLoading: false,
        error: err.response?.data?.message || err.message || 'An error occurred',
      });
    }
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [url]);

  useEffect(() => {
    fetch();
  }, [fetch]);

  return { ...state, refetch: fetch };
}
