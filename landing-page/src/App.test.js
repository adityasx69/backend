import '@testing-library/jest-dom';
import { fireEvent, render, screen } from '@testing-library/react';
import App from './App';

describe('App', () => {
  beforeEach(() => {
    global.fetch = jest.fn(() =>
      Promise.resolve({
        ok: true,
      })
    );
  });

  afterEach(() => {
    jest.restoreAllMocks();
  });

  test('renders the course platform and emits a click event', async () => {
    render(<App />);

    expect(
      screen.getByRole('heading', { name: 'Welcome to our Course Platform' })
    ).toBeInTheDocument();

    fireEvent.click(screen.getByRole('button', { name: 'Buy a course' }));

    expect(global.fetch).toHaveBeenCalledWith(
      'http://localhost:8080/producer/event',
      expect.objectContaining({
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ event: 'userClick' }),
      })
    );
  });
});
